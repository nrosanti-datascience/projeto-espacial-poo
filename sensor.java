// Interface dos sensores, tipo um contrato que obriga ter esses métodos
public interface sensor {
    double lerValor();               
    boolean verificarFuncionamento();
    String retornarTipo();           
}
