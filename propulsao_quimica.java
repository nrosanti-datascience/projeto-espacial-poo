public class propulsao_quimica extends sistema_propulsao {
    private double eficiencia;

    public propulsao_quimica(double eficiencia) {
        super();
        this.eficiencia = eficiencia;
    }

    @Override
    public double calcularEmpuxo() {
        // fórmula simples só pra simular
        double empuxo = potencia * eficiencia * 10;
        System.out.println("Empuxo gerado pela propulsão química: " + empuxo);
        return empuxo;
    }
}
