// Classe que guarda os dados da missão, com encapsulamento
public class dados_missao {
    private String coordenadas;
    private String codigoAcesso;
    private double nivelCombustivel;
    private String trajetoria;
    private int numeroTripulantes;

// construtor, já começa com combustível cheio    
    public dados_missao(String codigoAcesso) {
        this.codigoAcesso = codigoAcesso;
        this.nivelCombustivel = 100;
    }

// só mostra coordenadas se o código de acesso estiver certo    
    public String getCoordenadas(String codigo) {
        if (codigo.equals(this.codigoAcesso)) {
            return coordenadas;
        } else {
            return "Acesso negado!";
        }
    }

// só deixa mudar coordenadas se o código estiver certo    
    public void setCoordenadas(String codigo, String coordenadas) {
        if (codigo.equals(this.codigoAcesso)) {
            this.coordenadas = coordenadas;
        } else {
            System.out.println("Acesso negado!");
        }
    }

    public double getNivelCombustivel() {
        return nivelCombustivel;
    }

// muda o nível de combustível, mas só aceita valores entre 0 e 100
    public void setNivelCombustivel(double nivelCombustivel) {
        if (nivelCombustivel >= 0 && nivelCombustivel <= 100) {
            this.nivelCombustivel = nivelCombustivel;
            if (nivelCombustivel < 20) {
                System.out.println("ALERTA: Combustível abaixo de 20%!");
            }
        } else {
            System.out.println("Valor inválido para combustível.");
        }
    }

    public String getTrajetoria() {
        return trajetoria;
    }

    public void setTrajetoria(String trajetoria) {
        this.trajetoria = trajetoria;
    }

    public int getNumeroTripulantes() {
        return numeroTripulantes;
    }

    public void setNumeroTripulantes(int numeroTripulantes) {
        if (numeroTripulantes >= 0) {
            this.numeroTripulantes = numeroTripulantes;
        } else {
            System.out.println("Número de tripulantes inválido.");
        }
    }
}
