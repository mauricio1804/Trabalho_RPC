import java.rmi.Remote;
import java.rmi.RemoteException;

public interface PrevisaoTempo extends Remote {
    String consultarPrevisao(String cidade) throws RemoteException;
}
