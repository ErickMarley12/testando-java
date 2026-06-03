import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite o nome do time: ");
        String nomeDoTime = leitor.nextLine();

        System.out.print("Digite os pontos do time: ");
        int pontos = leitor.nextInt();

        boolean classificado = (pontos >= 45) ? true : false;

        System.out.println("\n---Resultado---");
        System.out.println("Time: " + nomeDoTime);
        System.out.println("Pontos: " + pontos);
        System.out.println("Status: " + (classificado ? "Classificado" : "Não Classificado"));

        leitor.close();
    }
}