package model;

import java.util.Date;

public class Factura {
    private int idFactura;
    private Date fecha;
    private int idCliente;
    private int idVendedor;

    public Factura(int idFactura, Date fecha, int idCliente, int idVendedor) {
        this.idFactura = idFactura;
        this.fecha = fecha;
        this.idCliente = idCliente;
        this.idVendedor = idVendedor;
    }

    public Factura(Date fecha, int idCliente, int idVendedor) {
        this(0, fecha, idCliente, idVendedor);
    }

    public int getIdFactura() { return idFactura; }
    public void setIdFactura(int idFactura) { this.idFactura = idFactura; }

    public Date getFecha() { return fecha; }
    public void setFecha(Date fecha) { this.fecha = fecha; }

    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int idCliente) { this.idCliente = idCliente; }

    public int getIdVendedor() { return idVendedor; }
    public void setIdVendedor(int idVendedor) { this.idVendedor = idVendedor; }
}

