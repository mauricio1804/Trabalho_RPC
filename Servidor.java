import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class Servidor {
    public static void main(String[] args) {
        try {
            // Define o hostname (use "localhost" para testes locais)
            System.setProperty("java.rmi.server.hostname", "192.168.0.17");

            // Cria o registry embutido na porta 1099
            LocateRegistry.createRegistry(1099);

            // Cria e registra o serviço remoto
            PrevisaoTempo servico = new PrevisaoTempoImpl();
            Naming.rebind("rmi://192.168.0.17:1099/PrevisaoTempo", servico);

            System.out.println("✅ Servidor de Previsão de Tempo ativo em localhost:1099");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
