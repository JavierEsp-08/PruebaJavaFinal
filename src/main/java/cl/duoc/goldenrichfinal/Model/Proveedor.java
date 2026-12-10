package cl.duoc.goldenrichfinal.Model;

public class Proveedor {
    private String rutEmpresa;
    private String razonSocial;
    private String correoContacto;
    private String paisOrigen;

    public Proveedor() {
    }

    public Proveedor(String rutEmpresa, String razonSocial, String correoContacto, String paisOrigen) {
        this.rutEmpresa = rutEmpresa;
        this.razonSocial = razonSocial;
        this.correoContacto = correoContacto;
        this.paisOrigen = paisOrigen;
    }

    public String getRutEmpresa() {
        return rutEmpresa;
    }

    public void setRutEmpresa(String rutEmpresa) {
        this.rutEmpresa = rutEmpresa;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getCorreoContacto() {
        return correoContacto;
    }

    public void setCorreoContacto(String correoContacto) {
        this.correoContacto = correoContacto;
    }

    public String getPaisOrigen() {
        return paisOrigen;
    }

    public void setPaisOrigen(String paisOrigen) {
        this.paisOrigen = paisOrigen;
    }

    @Override
    public String toString() {
        return rutEmpresa + " - " + razonSocial;
    }
}

