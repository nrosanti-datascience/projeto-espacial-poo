import java.util.Scanner;

public class sistema_monitoramento {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        sensor_temperatura temp = new sensor_temperatura();
        sensor_pressao pressao = new sensor_pressao();
        sensor_radiacao radiacao = new sensor_radiacao();

        propulsao_quimica quimica = new propulsao_quimica(0.8);
        propulsao_eletrica eletrica = new propulsao_eletrica(220);

        dados_missao dados = new dados_missao("1234");

        int opcao;
        do {
            System.out.println("\n=== SISTEMA DE MONITORAMENTO ESPACIAL ===");
            System.out.println("1 - Ler sensores");
            System.out.println("2 - Controlar propulsão química");
            System.out.println("3 - Controlar propulsão elétrica");
            System.out.println("4 - Gerenciar dados da missão");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();

            switch (opcao) {
                case 1:
                    System.out.println(temp.retornarTipo() + ": " + temp.lerValor());
                    System.out.println(pressao.retornarTipo() + ": " + pressao.lerValor());
                    System.out.println(radiacao.retornarTipo() + ": " + radiacao.lerValor());
                    break;

                case 2:
                    quimica.ligar();
                    quimica.acelerar(70);
                    quimica.calcularEmpuxo();
                    quimica.desligar();
                    break;

                case 3:
                    eletrica.ligar();
                    eletrica.acelerar(50);
                    eletrica.calcularEmpuxo();
                    eletrica.desligar();
                    break;

                case 4:
                    System.out.println("Combustível atual: " + dados.getNivelCombustivel());
                    dados.setNivelCombustivel(15); 
                    System.out.println("Combustível atualizado: " + dados.getNivelCombustivel());
                    break;

                case 0:
                    System.out.println("Encerrando sistema...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        scanner.close();
    }
}
