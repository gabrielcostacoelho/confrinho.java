// Classe que representa moeda Dólar.
// Conversão aproximada usando taxa fixa.
public class Dolar extends Moeda {

    private static final double TAXA = 5.0; // 1 dólar = 5 reais (exemplo)

    public Dolar(double valor) {
        super(valor);
    }

    @Override
    public double converterParaReal() {
        return valor * TAXA;
    }

    @Override
    public String getNome() {
        return "Dólar";
    }
}