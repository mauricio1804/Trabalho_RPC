import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;

public class PrevisaoTempoImpl extends UnicastRemoteObject implements PrevisaoTempo {
    private HashMap<String, String> dados;

    public PrevisaoTempoImpl() throws RemoteException {
        super();
        dados = new HashMap<>();
        dados.put("Guarapuava", "Sol com nuvens, 22°C");
        dados.put("Curitiba", "Chuva leve, 18°C");
        dados.put("Londrina", "Tempo limpo, 26°C");
    }

    public String consultarPrevisao(String cidade) throws RemoteException {
        System.out.println("Cliente consultou: " + cidade);
        return dados.getOrDefault(cidade, "Cidade não encontrada.");
    }
}
