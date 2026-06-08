public class propulsao_eletrica extends sistema_propulsao {
    private double voltagem; 
    public propulsao_eletrica(double voltagem) {
        super();
        this.voltagem = voltagem;
    }

    @Override
    public double calcularEmpuxo() {
        // fórmula simples só pra simular
        double empuxo = potencia * voltagem * 0.5; 
        System.out.println("Empuxo gerado pela propulsão elétrica: " + empuxo);
        return empuxo;
    }
}
