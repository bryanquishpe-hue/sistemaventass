package model;

public class Vendedor {
    private int idVendedor;
    private String nombre;
    private String usuario;
    private String password;

    public Vendedor(int idVendedor, String nombre, String usuario, String password) {
        this.idVendedor = idVendedor;
        this.nombre = nombre;
        this.usuario = usuario;
        this.password = password;
    }

    public Vendedor(String nombre, String usuario, String password) {
        this(0, nombre, usuario, password);
    }

    // Getters y Setters
    public int getIdVendedor() { return idVendedor; }
    public void setIdVendedor(int idVendedor) { this.idVendedor = idVendedor; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}

