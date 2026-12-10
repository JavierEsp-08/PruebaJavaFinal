package cl.duoc.goldenrichfinal.Model;

import java.time.LocalDate;

public class Suv extends Vehiculo implements Promocionable {
    private int corridasAsientos;
    private String traccion;

    public Suv() {
    }

    public Suv(String codigo, String marca, String modelo, int anio, LocalDate fechaIngreso,
               double precioBase, boolean esNuevo, String estadoComercial, Proveedor proveedor,
               int corridasAsientos, String traccion) {
        super(codigo, marca, modelo, anio, fechaIngreso, precioBase, esNuevo, estadoComercial, proveedor);
        this.corridasAsientos = corridasAsientos;
        this.traccion = traccion;
    }

    @Override
    public double calcularPrecioFinal() {
        double total = (getPrecioBase() * (1 + IVA)) + 1100000;
        if (corridasAsientos == 3) {
            total += 900000;
        }
        if ("4x4".equalsIgnoreCase(traccion) || "AWD".equalsIgnoreCase(traccion)) {
            total += 1500000;
        }
        return total;
    }

    @Override
    public String getTipo() {
        return "SUV";
    }

    @Override
    public double aplicarBonoFinanciamiento(double porcentajeDescuento) {
        double precio = calcularPrecioFinal();
        return precio - (precio * (porcentajeDescuento / 100.0));
    }

    @Override
    public String generarEtiquetaPromocional() {
        return "PROMO SUV " + getMarca() + " " + getModelo() + " (" + corridasAsientos + " corridas - " + traccion + ")";
    }

    public int getCorridasAsientos() {
        return corridasAsientos;
    }

    public void setCorridasAsientos(int corridasAsientos) {
        this.corridasAsientos = corridasAsientos;
    }

    public String getTraccion() {
        return traccion;
    }

    public void setTraccion(String traccion) {
        this.traccion = traccion;
    }
}