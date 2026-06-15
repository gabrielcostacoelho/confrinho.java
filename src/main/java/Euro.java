// Classe que representa moeda Euro.
// Conversão aproximada usando taxa fixa.
public class Euro extends Moeda {

    private static final double TAXA = 6.0; // 1 euro = 6 reais (exemplo)

    public Euro(double valor) {
        super(valor);
    }

    @Override
    public double converterParaReal() {
        return valor * TAXA;
    }

    @Override
    public String getNome() {
        return "Euro";
    }
}