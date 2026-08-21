import java.util.ArrayList;
import java.util.List;

public class CentralDeAlertas {

    private static final CentralDeAlertas instancia =
            new CentralDeAlertas();

    private final List<String> mensagens = new ArrayList<>();

    private CentralDeAlertas() {
    }

    public static CentralDeAlertas getInstancia() {
        return instancia;
    }

    public synchronized void enviarAlerta(String orgao, String mensagem) {
        mensagens.add(orgao + ": " + mensagem);
    }

    public synchronized List<String> getAlertas() {
        return new ArrayList<>(mensagens);
    }
}
