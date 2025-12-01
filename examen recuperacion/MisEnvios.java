public class MisEnvios {

    public static void main(String[] args) {

        GestorEnvios gestor = new GestorEnvios(4);

        // 2 envíos locales
        Envio e1 = new EnvioLocal("L01","johan jimenez", 15000, 10);
        Envio e2 = new EnvioLocal("L02", "maria lopez", 20000, 25);

        // 2 envíos internacionales
        Envio e3 = new EnvioInternacional("I01", "juan Vera", 50000, 15000);
        Envio e4 = new EnvioInternacional("I02", "yenifer Castillo", 70000, 20000);

        gestor.agregarEnvio(e1);
        gestor.agregarEnvio(e2);
        gestor.agregarEnvio(e3);
        gestor.agregarEnvio(e4);

        double total = 0;

        for (Envio e : gestor.getEnvios()) {
            if (e != null) {
                System.out.println(e.obtenerDetalles());

                if (e instanceof EnvioInternacional) {
                    EnvioInternacional ei = (EnvioInternacional) e;
                    total += e.getCostoBase() + ei.getImpuestoAduana();
                } else {
                    total += e.getCostoBase();
                }
            }
        }

        System.out.println("\nCosto Total de Envíos: " + total);
    }
}