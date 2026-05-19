package quiz.server;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.logging.Logger;

public class QuizServer {

    private static final Logger LOG = Logger.getLogger(QuizServer.class.getName());
    public static final int    RMI_PORT     = 1099;
    public static final String SERVICE_NAME = "QuizService";

    public static void main(String[] args) {
        try {
            QuizServiceImpl service = new QuizServiceImpl();

            Registry registry = LocateRegistry.createRegistry(RMI_PORT);
            registry.rebind(SERVICE_NAME, service);

            LOG.info("╔══════════════════════════════════════════╗");
            LOG.info("║   QUIZ MULTIPLAYER — SERVIDOR RMI        ║");
            LOG.info("╠══════════════════════════════════════════╣");
            LOG.info("║  Porta  : 1099                           ║");
            LOG.info("║  Serviço: QuizService                    ║");
            LOG.info("║  Aguardando jogadores...                 ║");
            LOG.info("╚══════════════════════════════════════════╝");

        } catch (Exception e) {
            LOG.severe("Erro ao iniciar servidor: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}