package vallegrande.edu.pe.view;

import vallegrande.edu.pe.model.Computer;
import vallegrande.edu.pe.database.ComputerDao;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

public class FrmComputer extends JFrame {

    private JTextField txtCodigo, txtRam, txtAlmacenamiento, txtFechaMantenimiento, txtFechaRegistro;
    private JComboBox<String> cbTipoEquipo, cbMarca, cbModelo, cbSO;
    private JRadioButton rbActivo, rbInactivo;
    private JButton btnRegistrar, btnModificar, btnEliminar, btnLimpiar;
    private JTable tableComputers;
    private DefaultTableModel modelo;

    private ComputerDao computerDao;
    private Integer codigoActual = null; // Para saber si estamos modificando

    public FrmComputer() {
        computerDao = new ComputerDao();
        initComponents();
        listarComputers();
    }

    private void initComponents() {
        setTitle("Inventario de Computadoras");
        setSize(900, 550);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new BoxLayout(panelPrincipal, BoxLayout.Y_AXIS));
        add(panelPrincipal);

        // PANEL DE FORMULARIO
        JPanel panelForm = new JPanel(new GridLayout(10, 2, 10, 10));
        panelForm.setBorder(BorderFactory.createTitledBorder("Datos de la Computadora"));

        txtCodigo = new JTextField();
        cbTipoEquipo = new JComboBox<>(new String[]{"Laptop", "PC de escritorio"});
        cbMarca = new JComboBox<>(new String[]{"HP", "Dell", "Lenovo", "Asus", "Acer"});
        cbModelo = new JComboBox<>();
        cbSO = new JComboBox<>(new String[]{"Windows 10", "Windows 11", "Linux"});
        txtRam = new JTextField();
        txtAlmacenamiento = new JTextField();
        txtFechaMantenimiento = new JTextField();
        txtFechaRegistro = new JTextField();

        // Estado
        rbActivo = new JRadioButton("Activo");
        rbInactivo = new JRadioButton("Inactivo");
        rbActivo.setSelected(true);
        ButtonGroup estadoGroup = new ButtonGroup();
        estadoGroup.add(rbActivo);
        estadoGroup.add(rbInactivo);

        panelForm.add(new JLabel("Código:")); panelForm.add(txtCodigo);
        panelForm.add(new JLabel("Tipo de equipo:")); panelForm.add(cbTipoEquipo);
        panelForm.add(new JLabel("Marca:")); panelForm.add(cbMarca);
        panelForm.add(new JLabel("Modelo:")); panelForm.add(cbModelo);
        panelForm.add(new JLabel("Sistema operativo:")); panelForm.add(cbSO);
        panelForm.add(new JLabel("RAM (GB):")); panelForm.add(txtRam);
        panelForm.add(new JLabel("Almacenamiento (GB):")); panelForm.add(txtAlmacenamiento);
        panelForm.add(new JLabel("Fecha mantenimiento:")); panelForm.add(txtFechaMantenimiento);
        panelForm.add(new JLabel("Fecha registro:")); panelForm.add(txtFechaRegistro);
        panelForm.add(new JLabel("Estado:"));
        JPanel panelEstado = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelEstado.add(rbActivo); panelEstado.add(rbInactivo);
        panelForm.add(panelEstado);

        panelPrincipal.add(panelForm);

        // BOTONES
        JPanel panelButtons = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        btnRegistrar = new JButton("Registrar"); btnRegistrar.setBackground(new Color(102,204,255));
        btnModificar = new JButton("Modificar"); btnModificar.setBackground(new Color(255,204,102));
        btnEliminar = new JButton("Eliminar"); btnEliminar.setBackground(new Color(255,102,102));
        btnLimpiar = new JButton("Limpiar"); btnLimpiar.setBackground(new Color(153,255,153));

        panelButtons.add(btnRegistrar); panelButtons.add(btnModificar);
        panelButtons.add(btnEliminar); panelButtons.add(btnLimpiar);
        panelPrincipal.add(panelButtons);

        // TABLA
        modelo = new DefaultTableModel();
        modelo.setColumnIdentifiers(new String[]{"Código","Tipo","Marca","Modelo","SO","RAM","Alm","F. Mant","F. Reg","Estado"});
        tableComputers = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tableComputers);
        scroll.setPreferredSize(new Dimension(850, 180));
        panelPrincipal.add(scroll);

        // ACCIONES
        btnRegistrar.addActionListener(e -> registrarComputer());
        btnModificar.addActionListener(e -> cargarParaModificar());
        btnEliminar.addActionListener(e -> eliminarComputer());
        btnLimpiar.addActionListener(e -> limpiarCampos());

        tableComputers.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int fila = tableComputers.getSelectedRow();
                if(fila >= 0) {
                    txtCodigo.setText(tableComputers.getValueAt(fila,0).toString());
                    cbTipoEquipo.setSelectedItem(tableComputers.getValueAt(fila,1));
                    cbMarca.setSelectedItem(tableComputers.getValueAt(fila,2));
                    cbModelo.setSelectedItem(tableComputers.getValueAt(fila,3));
                    cbSO.setSelectedItem(tableComputers.getValueAt(fila,4));
                    txtRam.setText(tableComputers.getValueAt(fila,5).toString());
                    txtAlmacenamiento.setText(tableComputers.getValueAt(fila,6).toString());
                    txtFechaMantenimiento.setText(tableComputers.getValueAt(fila,7).toString());
                    txtFechaRegistro.setText(tableComputers.getValueAt(fila,8).toString());
                    String estado = tableComputers.getValueAt(fila,9).toString();
                    if(estado.equalsIgnoreCase("Activo")) rbActivo.setSelected(true);
                    else rbInactivo.setSelected(true);
                }
            }
        });

        // Actualizar modelos según marca
        cbMarca.addActionListener(e -> actualizarModelos());
        actualizarModelos(); // Inicializar modelos al inicio
    }

    private void actualizarModelos() {
        String marca = (String) cbMarca.getSelectedItem();
        cbModelo.removeAllItems();

        if(marca == null) return;

        switch(marca) {
            case "HP":
                cbModelo.addItem("Pavilion");
                cbModelo.addItem("EliteBook");
                cbModelo.addItem("Omen");
                break;
            case "Dell":
                cbModelo.addItem("Inspiron");
                cbModelo.addItem("XPS");
                cbModelo.addItem("Latitude");
                break;
            case "Lenovo":
                cbModelo.addItem("ThinkPad");
                cbModelo.addItem("IdeaPad");
                cbModelo.addItem("Legion");
                break;
            case "Asus":
                cbModelo.addItem("ZenBook");
                cbModelo.addItem("VivoBook");
                cbModelo.addItem("ROG");
                break;
            case "Acer":
                cbModelo.addItem("Aspire");
                cbModelo.addItem("Nitro");
                cbModelo.addItem("Predator");
                break;
        }
    }

    // Cargar datos en formulario para modificar
    private void cargarParaModificar() {
        try {
            String input = JOptionPane.showInputDialog(this, "Ingresa el código del registro a modificar:");
            if(input == null || input.isEmpty()) return;

            int codigo = Integer.parseInt(input);
            Computer c = computerDao.buscarPorCodigo(codigo); // Debes implementar este método
            if(c != null){
                codigoActual = c.getCodigo();
                cbTipoEquipo.setSelectedItem(c.getTipoEquipo());
                cbMarca.setSelectedItem(c.getMarca());
                actualizarModelos();
                cbModelo.setSelectedItem(c.getModelo());
                cbSO.setSelectedItem(c.getSistemaOperativo());
                txtRam.setText(String.valueOf(c.getRam()));
                txtAlmacenamiento.setText(String.valueOf(c.getAlmacenamiento()));
                txtFechaMantenimiento.setText(c.getFechaMantenimiento());
                txtFechaRegistro.setText(c.getFechaRegistro());
                if(c.getEstado().equalsIgnoreCase("Activo")) rbActivo.setSelected(true);
                else rbInactivo.setSelected(true);
            } else {
                JOptionPane.showMessageDialog(this,"Código no encontrado");
            }
        } catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(this,"Código inválido");
        }
    }

    private void registrarComputer() {
        try {
            if(txtCodigo.getText().isEmpty() ||
                    txtRam.getText().isEmpty() ||
                    txtAlmacenamiento.getText().isEmpty() ||
                    cbTipoEquipo.getSelectedItem() == null ||
                    cbMarca.getSelectedItem() == null ||
                    cbModelo.getSelectedItem() == null ||
                    cbSO.getSelectedItem() == null) {

                JOptionPane.showMessageDialog(this, "Por favor, completa todos los campos obligatorios.");
                return;
            }

            Computer c = new Computer(
                    cbTipoEquipo.getSelectedItem().toString(),
                    cbMarca.getSelectedItem().toString(),
                    cbModelo.getSelectedItem().toString(),
                    cbSO.getSelectedItem().toString(),
                    Integer.parseInt(txtRam.getText()),
                    Integer.parseInt(txtAlmacenamiento.getText()),
                    txtFechaMantenimiento.getText(),
                    txtFechaRegistro.getText(),
                    rbActivo.isSelected() ? "Activo" : "Inactivo"
            );

            if(codigoActual != null){
                c.setCodigo(codigoActual);
                if(computerDao.modificar(c)){
                    JOptionPane.showMessageDialog(this,"Registro modificado correctamente");
                    listarComputers();
                    limpiarCampos();
                    codigoActual = null;
                } else {
                    JOptionPane.showMessageDialog(this,"Error al modificar");
                }
            } else {
                if(computerDao.registrar(c)){
                    JOptionPane.showMessageDialog(this,"Registrado correctamente");
                    listarComputers();
                    limpiarCampos();
                } else {
                    JOptionPane.showMessageDialog(this,"Error al registrar");
                }
            }

        } catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(this, "Revisa los valores numéricos (RAM o Almacenamiento)");
        }
    }

    private void eliminarComputer() {
        try {
            String input = JOptionPane.showInputDialog(this, "Ingresa el código del registro a eliminar:");
            if(input == null || input.isEmpty()) return;

            int codigo = Integer.parseInt(input);
            if(computerDao.eliminar(codigo)){
                JOptionPane.showMessageDialog(this,"Registro eliminado correctamente");
                listarComputers();
                limpiarCampos();
                if(codigoActual != null && codigoActual == codigo) codigoActual = null;
            } else {
                JOptionPane.showMessageDialog(this,"Código no encontrado");
            }

        } catch(NumberFormatException ex){
            JOptionPane.showMessageDialog(this,"Código inválido");
        }
    }

    private void listarComputers() {
        List<Computer> lista = computerDao.listar();
        modelo.setRowCount(0);
        for(Computer c : lista){
            modelo.addRow(new Object[]{
                    c.getCodigo(), c.getTipoEquipo(), c.getMarca(), c.getModelo(),
                    c.getSistemaOperativo(), c.getRam(), c.getAlmacenamiento(),
                    c.getFechaMantenimiento(), c.getFechaRegistro(), c.getEstado()
            });
        }
    }

    private void limpiarCampos() {
        txtCodigo.setText("");
        cbTipoEquipo.setSelectedIndex(0);
        cbMarca.setSelectedIndex(0);
        actualizarModelos();
        cbModelo.setSelectedIndex(0);
        cbSO.setSelectedIndex(0);
        txtRam.setText("");
        txtAlmacenamiento.setText("");
        txtFechaMantenimiento.setText("");
        txtFechaRegistro.setText("");
        rbActivo.setSelected(true);
        tableComputers.clearSelection();
        codigoActual = null;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmComputer().setVisible(true));
    }
}
