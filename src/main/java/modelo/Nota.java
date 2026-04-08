package modelo;

public class Nota {
    private double valor;

    public Nota(double valor) {
        this.valor = normalize(valor);
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = normalize(valor);
    }

    private double normalize(double v) {
        if (v < 0) return 0;
        if (v > 5) return 5;
        return v;
    }
}

