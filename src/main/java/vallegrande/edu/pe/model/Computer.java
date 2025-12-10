package vallegrande.edu.pe.model;

public class Computer {
    private int codigo;
    private String tipoEquipo;
    private String marca;
    private String modelo;
    private String sistemaOperativo;
    private int ram;
    private int almacenamiento;
    private String fechaMantenimiento;
    private String fechaRegistro;
    private String estado;

    // Constructor para listar y modificar registros con código
    public Computer(int codigo, String tipoEquipo, String marca, String modelo,
                    String sistemaOperativo, int ram, int almacenamiento,
                    String fechaMantenimiento, String fechaRegistro, String estado) {
        this.codigo = codigo;
        this.tipoEquipo = tipoEquipo;
        this.marca = marca;
        this.modelo = modelo;
        this.sistemaOperativo = sistemaOperativo;
        this.ram = ram;
        this.almacenamiento = almacenamiento;
        this.fechaMantenimiento = fechaMantenimiento;
        this.fechaRegistro = fechaRegistro;
        this.estado = estado;
    }

    // 🔹 Nuevo constructor para registrar (sin código)
    public Computer(String tipoEquipo, String marca, String modelo,
                    String sistemaOperativo, int ram, int almacenamiento,
                    String fechaMantenimiento, String fechaRegistro, String estado) {
        this.tipoEquipo = tipoEquipo;
        this.marca = marca;
        this.modelo = modelo;
        this.sistemaOperativo = sistemaOperativo;
        this.ram = ram;
        this.almacenamiento = almacenamiento;
        this.fechaMantenimiento = fechaMantenimiento;
        this.fechaRegistro = fechaRegistro;
        this.estado = estado;
    }

    // Getters y setters para todos los campos
    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }

    public String getTipoEquipo() { return tipoEquipo; }
    public void setTipoEquipo(String tipoEquipo) { this.tipoEquipo = tipoEquipo; }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public String getModelo() { return modelo; }
    public void setModelo(String modelo) { this.modelo = modelo; }

    public String getSistemaOperativo() { return sistemaOperativo; }
    public void setSistemaOperativo(String sistemaOperativo) { this.sistemaOperativo = sistemaOperativo; }

    public int getRam() { return ram; }
    public void setRam(int ram) { this.ram = ram; }

    public int getAlmacenamiento() { return almacenamiento; }
    public void setAlmacenamiento(int almacenamiento) { this.almacenamiento = almacenamiento; }

    public String getFechaMantenimiento() { return fechaMantenimiento; }
    public void setFechaMantenimiento(String fechaMantenimiento) { this.fechaMantenimiento = fechaMantenimiento; }

    public String getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(String fechaRegistro) { this.fechaRegistro = fechaRegistro; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
