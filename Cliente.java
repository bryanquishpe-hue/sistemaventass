package model;

public class Cliente {
    private int idCliente;
    private String nombre;
    private String cedula;
    private String direccion;
    private String telefono;

    public Cliente(int idCliente, String nombre, String cedula, String direccion, String telefono) {
        this.idCliente = idCliente;
        this.nombre = nombre;
        this.cedula = cedula;
        this.direccion = direccion;
        this.telefono = telefono;
    }

    public Cliente(String nombre, String cedula, String direccion, String telefono) {
        this(0, nombre, cedula, direccion, telefono);
    }

    // Getters y Setters
    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
}

