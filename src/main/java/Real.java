// Classe que representa moeda Real.
// Como já é Real, a conversão retorna o próprio valor.
public class Real extends Moeda {

    public Real(double valor) {
        super(valor);
    }

    @Override
    public double converterParaReal() {
        return valor;
    }

    @Override
    public String getNome() {
        return "Real";
    }
}