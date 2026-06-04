package mensajeria.modelo;

import java.util.Objects;

public class PaqueteEnvio {

    private String numeroGuia;
    private String remitente;
    private String destinatario;
    private String ciudadDestino;
    private String tipoPaquete;
    private double pesoKg;
    private String estado;

    public PaqueteEnvio(String numeroGuia, String remitente, String destinatario,
                        String ciudadDestino, String tipoPaquete, double pesoKg) {
        this.numeroGuia = numeroGuia;
        this.remitente = remitente;
        this.destinatario = destinatario;
        this.ciudadDestino = ciudadDestino;
        this.tipoPaquete = tipoPaquete;
        this.pesoKg = pesoKg;
        this.estado = "PENDIENTE";
    }

    public String getNumeroGuia() {
        return numeroGuia;
    }

    public void setNumeroGuia(String numeroGuia) {
        this.numeroGuia = numeroGuia;
    }

    public String getRemitente() {
        return remitente;
    }

    public void setRemitente(String remitente) {
        this.remitente = remitente;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public void setDestinatario(String destinatario) {
        this.destinatario = destinatario;
    }

    public String getCiudadDestino() {
        return ciudadDestino;
    }

    public void setCiudadDestino(String ciudadDestino) {
        this.ciudadDestino = ciudadDestino;
    }

    public String getTipoPaquete() {
        return tipoPaquete;
    }

    public void setTipoPaquete(String tipoPaquete) {
        this.tipoPaquete = tipoPaquete;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "PaqueteEnvio{" +
                "numeroGuia='" + numeroGuia + '\'' +
                ", remitente='" + remitente + '\'' +
                ", destinatario='" + destinatario + '\'' +
                ", ciudadDestino='" + ciudadDestino + '\'' +
                ", tipoPaquete='" + tipoPaquete + '\'' +
                ", pesoKg=" + pesoKg +
                ", estado='" + estado + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PaqueteEnvio that)) return false;
        return Objects.equals(numeroGuia, that.numeroGuia);
    }

    @Override
    public int hashCode() {
        return Objects.hash(numeroGuia);
    }
}