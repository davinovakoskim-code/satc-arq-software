public class Policia {

    private CentralDeAlertas central =
            CentralDeAlertas.getInstancia();

    public void enviarAlerta(String mensagem) {
        central.enviarAlerta("Polícia", mensagem);
    }

    public void listarAlertas() {
        System.out.println("\nAlertas vistos pela Polícia:");

        for (String alerta : central.getAlertas()) {
            System.out.println(alerta);
        }
    }
}
