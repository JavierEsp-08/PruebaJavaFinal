package cl.duoc.goldenrichfinal.Model;

import java.time.LocalDate;

public class Camioneta extends Vehiculo {
    private int capacidadCarga;
    private String tipoCabina;

    public Camioneta() {
    }

    public Camioneta(String codigo, String marca, String modelo, int anio, LocalDate fechaIngreso,
                     double precioBase, boolean esNuevo, String estadoComercial, Proveedor proveedor,
                     int capacidadCarga, String tipoCabina) {
        super(codigo, marca, modelo, anio, fechaIngreso, precioBase, esNuevo, estadoComercial, proveedor);
        this.capacidadCarga = capacidadCarga;
        this.tipoCabina = tipoCabina;
    }

    @Override
    public double calcularPrecioFinal() {
        double total = (getPrecioBase() * (1 + IVA)) + 600000;
        if ("Doble".equalsIgnoreCase(tipoCabina)) {
            total += 1300000;
        }
        if (capacidadCarga > 1000) {
            total += 750000;
        }
        return total;
    }

    @Override
    public String getTipo() {
        return "Camioneta";
    }

    public int getCapacidadCarga() {
        return capacidadCarga;
    }

    public void setCapacidadCarga(int capacidadCarga) {
        this.capacidadCarga = capacidadCarga;
    }

    public String getTipoCabina() {
        return tipoCabina;
    }

    public void setTipoCabina(String tipoCabina) {
        this.tipoCabina = tipoCabina;
    }
}


