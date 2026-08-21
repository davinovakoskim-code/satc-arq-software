public class Bombeiros {

    private CentralDeAlertas central =
            CentralDeAlertas.getInstancia();

    public void enviarAlerta(String mensagem) {
        central.enviarAlerta("Bombeiros", mensagem);
    }

    public void listarAlertas() {
        System.out.println("\nAlertas vistos pelos Bombeiros:");

        for (String alerta : central.getAlertas()) {
            System.out.println(alerta);
        }
    }
}
