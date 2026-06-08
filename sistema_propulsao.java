public abstract class sistema_propulsao {
    protected boolean ligado;
    protected int potencia; 

    public sistema_propulsao() {
        this.ligado = false;
        this.potencia = 0;
    }

    public void ligar() {
        ligado = true;
        System.out.println("Sistema de propulsão ligado.");
    }

    public void desligar() {
        ligado = false;
        potencia = 0;
        System.out.println("Sistema de propulsão desligado.");
    }

    public void acelerar(int potencia) {
        if (potencia < 0 || potencia > 100) {
            System.out.println("Valor inválido! Potência deve estar entre 0 e 100.");
        } else {
            this.potencia = potencia;
            System.out.println("Acelerando com " + potencia + "% de potência.");
        }
    }

    public abstract double calcularEmpuxo();
}
