package vallegrande.edu.pe.view;

import javax.swing.SwingUtilities;

public class ProjectApplication {
    public static void main(String[] args) {
        // Ejecuta el formulario de manera segura en el hilo de Swing
        SwingUtilities.invokeLater(() -> {
            FrmComputer frm = new FrmComputer();
            frm.setVisible(true); // Muestra el CRUD completo
        });
    }
}
