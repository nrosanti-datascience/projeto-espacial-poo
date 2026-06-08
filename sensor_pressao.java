import java.util.Random;

public class sensor_pressao implements sensor {
    private Random random;

    public sensor_pressao() {
        this.random = new Random();
    }

    @Override
    public double lerValor() {
        return random.nextDouble() * 2000;
    }

    @Override
    public boolean verificarFuncionamento() {
        return true;
    }

    @Override
    public String retornarTipo() {
        return "Sensor de Pressão";
    }
}
