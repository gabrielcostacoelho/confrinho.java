// Classe responsável por armazenar e gerenciar as moedas.
// Usa um ArrayList para permitir adicionar, remover e listar.
import java.util.ArrayList;

public class Cofrinho {

    private ArrayList<Moeda> moedas = new ArrayList<>();
    // Adiciona moeda ao cofrinho
    public void adicionar(Moeda m) {
        moedas.add(m);
    }
    // Remove moeda pelo índice informado pelo usuário
    public boolean remover(int index) {
        if (index < 0 || index >= moedas.size()) {
            return false;
        }
        moedas.remove(index);
        return true;
    }
    // Lista todas as moedas com índice para remoção
    public void listar() {
        if (moedas.isEmpty()) {
            System.out.println("Cofrinho vazio.");
            return;
        }

        for (int i = 0; i < moedas.size(); i++) {
            System.out.println(i + " - " + moedas.get(i));
        }
    }
    // Soma todas as moedas já convertidas para Real
    public double calcularTotal() {
        double total = 0;
        for (Moeda m : moedas) {
            total += m.converterParaReal();
        }
        return total;
    }
}