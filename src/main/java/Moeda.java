// Classe abstrata base para qualquer tipo de moeda.
// Define o valor e obriga as subclasses a implementar conversão e nome.
public abstract class Moeda {
    protected double valor;
    // Construtor que recebe o valor da moeda
    public Moeda(double valor) {
        this.valor = valor;
    }
    // Método que cada moeda deve implementar para converter para Real
    public abstract double converterParaReal();
    // Retorna o nome da moeda (Real, Dólar, Euro...)
    public abstract String getNome();
    // Exibe a moeda no formato: Nome - valor
    @Override
    public String toString() {
        return getNome() + " - " + valor;
    }
}