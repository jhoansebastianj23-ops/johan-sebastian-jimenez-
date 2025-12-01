public class EnvioLocal extends Envio {

    private int distanciaKm;

    public EnvioLocal(String codigo, String destinatario, double costoBase, int distanciaKm) {
        super(codigo, destinatario, costoBase);
        this.distanciaKm = distanciaKm;
    }

    @Override
    public String obtenerDetalles() {
        return super.obtenerDetalles() + " - Distancia: " + distanciaKm + " km";
    }
}