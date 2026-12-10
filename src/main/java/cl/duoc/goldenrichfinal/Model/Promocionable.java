package cl.duoc.goldenrichfinal.Model;

public interface Promocionable {
    double aplicarBonoFinanciamiento(double porcentajeDescuento);
    String generarEtiquetaPromocional();
}