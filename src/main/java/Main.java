// Classe principal responsável por exibir o menu
// e controlar as operações do cofrinho.
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
        Cofrinho cofre = new Cofrinho();
        // Loop principal do menu
        while (true) {
            System.out.println("\nCOFRINHO:");
            System.out.println("1 - Adicionar Moeda");
            System.out.println("2 - Remover Moeda");
            System.out.println("3 - Listar Moedas");
            System.out.println("4 - Calcular total convertido para Real");
            System.out.println("0 - Encerrar");
            System.out.print("Opção: ");
            String opcao = teclado.nextLine();

            switch (opcao) {
                case "1":
                    // Escolha do tipo de moeda
                    System.out.println("Escolha o tipo de moeda:");
                    System.out.println("1 - Real");
                    System.out.println("2 - Dólar");
                    System.out.println("3 - Euro");
                    System.out.print("Tipo: ");
                    String tipo = teclado.nextLine();

                    System.out.print("Digite o valor: ");
                    double valor = Double.parseDouble(teclado.nextLine().replace(",", "."));

                    Moeda m = null;

                    if (tipo.equals("1")) m = new Real(valor);
                    else if (tipo.equals("2")) m = new Dolar(valor);
                    else if (tipo.equals("3")) m = new Euro(valor);
                    else {
                        System.out.println("Tipo inválido.");
                        break;
                    }

                    cofre.adicionar(m);
                    System.out.println("Moeda adicionada!");
                    break;

                case "2":
                    cofre.listar();
                    System.out.print("Informe o índice da moeda a remover: ");
                    int idx = Integer.parseInt(teclado.nextLine());
                    if (cofre.remover(idx)) {
                        System.out.println("Removida com sucesso!");
                    } else {
                        System.out.println("Índice inválido.");
                    }
                    break;

                case "3":
                    cofre.listar();
                    break;

                case "4":
                    System.out.println("Total convertido para real: R$ " + cofre.calcularTotal());
                    break;

                case "0":
                    System.out.println("Encerrando.");
                    teclado.close();
                    return;

                default:
                    System.out.println("Opção inválida.");
            }
        }
    }
}
