public class Samu {

    private CentralDeAlertas central =
            CentralDeAlertas.getInstancia();

    public void enviarAlerta(String mensagem) {
        central.enviarAlerta("SAMU", mensagem);
    }

    public void listarAlertas() {
        System.out.println("\nAlertas vistos pelo SAMU:");

        for (String alerta : central.getAlertas()) {
            System.out.println(alerta);
        }
    }
}
