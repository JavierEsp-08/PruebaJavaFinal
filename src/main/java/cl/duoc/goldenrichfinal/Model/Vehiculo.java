package cl.duoc.goldenrichfinal.Model;

import java.time.LocalDate;

public abstract class Vehiculo {
    public static final double IVA = 0.19;

    private String codigo;
    private String marca;
    private String modelo;
    private int anio;
    private LocalDate fechaIngreso;
    private double precioBase;
    private boolean esNuevo;
    private String estadoComercial;
    private Proveedor proveedor;

    public Vehiculo() {
    }

    public Vehiculo(String codigo, String marca, String modelo, int anio, LocalDate fechaIngreso,
                    double precioBase, boolean esNuevo, String estadoComercial, Proveedor proveedor) {
        this.codigo = codigo;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.fechaIngreso = fechaIngreso;
        this.precioBase = precioBase;
        this.esNuevo = esNuevo;
        this.estadoComercial = estadoComercial;
        this.proveedor = proveedor;
    }

    public abstract double calcularPrecioFinal();

    public abstract String getTipo();

    // Sobrecarga de método (IL 1.2)
    public double calcularPrecioFinal(double descuentoDirecto) {
        return Math.max(0, calcularPrecioFinal() - descuentoDirecto);
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }

    public boolean isEsNuevo() {
        return esNuevo;
    }

    public void setEsNuevo(boolean esNuevo) {
        this.esNuevo = esNuevo;
    }

    public String getEstadoComercial() {
        return estadoComercial;
    }

    public void setEstadoComercial(String estadoComercial) {
        this.estadoComercial = estadoComercial;
    }

    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

    public String getDescripcionProveedor() {
        return proveedor != null ? proveedor.getRazonSocial() + " (" + proveedor.getRutEmpresa() + ")" : "";
    }
}

