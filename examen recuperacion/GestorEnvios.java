public class GestorEnvios {

    private Envio[] envios;
    private int contador;

    public GestorEnvios(int capacidad) {
        envios = new Envio[capacidad];
        contador = 0;
    }

    public void agregarEnvio(Envio e) {
        if (contador < envios.length) {
            envios[contador] = e;
            contador++;
        }
    }

    public Envio[] getEnvios() {
        return envios;
    }
}