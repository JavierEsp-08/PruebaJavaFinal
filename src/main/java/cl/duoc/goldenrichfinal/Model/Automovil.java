package cl.duoc.goldenrichfinal.Model;

import java.time.LocalDate;

public class Automovil extends Vehiculo implements Promocionable {
    private String tipoCarroceria;
    private String tipoTransmision;

    public Automovil() {
    }

    public Automovil(String codigo, String marca, String modelo, int anio, LocalDate fechaIngreso,
                     double precioBase, boolean esNuevo, String estadoComercial, Proveedor proveedor,
                     String tipoCarroceria, String tipoTransmision) {
        super(codigo, marca, modelo, anio, fechaIngreso, precioBase, esNuevo, estadoComercial, proveedor);
        this.tipoCarroceria = tipoCarroceria;
        this.tipoTransmision = tipoTransmision;
    }

    @Override
    public double calcularPrecioFinal() {
        double total = getPrecioBase() * (1 + IVA);
        if ("Automática".equalsIgnoreCase(tipoTransmision)) {
            total += 850000;
        }
        if ("Coupé".equalsIgnoreCase(tipoCarroceria)) {
            total += 1200000;
        }
        return total;
    }

    @Override
    public String getTipo() {
        return "Automóvil";
    }

    @Override
    public double aplicarBonoFinanciamiento(double porcentajeDescuento) {
        double precio = calcularPrecioFinal();
        return precio - (precio * (porcentajeDescuento / 100.0));
    }

    @Override
    public String generarEtiquetaPromocional() {
        return "OFERTA AUTOMÓVIL " + getMarca() + " " + getModelo() + " (" + tipoCarroceria + " - " + tipoTransmision + ")";
    }

    public String getTipoCarroceria() {
        return tipoCarroceria;
    }

    public void setTipoCarroceria(String tipoCarroceria) {
        this.tipoCarroceria = tipoCarroceria;
    }

    public String getTipoTransmision() {
        return tipoTransmision;
    }

    public void setTipoTransmision(String tipoTransmision) {
        this.tipoTransmision = tipoTransmision;
    }
}


