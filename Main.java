public class Main {

    public static void main(String[] args) {

        Policia policia = new Policia();
        Bombeiros bombeiros = new Bombeiros();
        Samu samu = new Samu();

        policia.enviarAlerta("Assalto no centro da cidade.");
        bombeiros.enviarAlerta("Incêndio em uma residência.");
        samu.enviarAlerta("Acidente com vítimas.");

        policia.listarAlertas();
        bombeiros.listarAlertas();
        samu.listarAlertas();

        CentralDeAlertas central1 = CentralDeAlertas.getInstancia();
        CentralDeAlertas central2 = CentralDeAlertas.getInstancia();

        System.out.println("\nHash da primeira central: "
                + central1.hashCode());

        System.out.println("Hash da segunda central: "
                + central2.hashCode());

        System.out.println("É o mesmo objeto? "
                + (central1 == central2));
    }
}
