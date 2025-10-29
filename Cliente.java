import java.rmi.Naming;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {
        try {
            PrevisaoTempo stub = (PrevisaoTempo) Naming.lookup("rmi://localhost:1099/PrevisaoTempo");
            Scanner scanner = new Scanner(System.in);
            System.out.print("Digite a cidade para consultar a previsão: ");
            String cidade = scanner.nextLine();
            String resposta = stub.consultarPrevisao(cidade);
            System.out.println("Previsão: " + resposta);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
