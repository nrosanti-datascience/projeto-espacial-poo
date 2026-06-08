import java.util.Random;

public class sensor_radiacao implements sensor {
    private Random random;

    public sensor_radiacao() {
        this.random = new Random();
    }

    @Override
    public double lerValor() {
        return random.nextDouble() * 500;
    }

    @Override
    public boolean verificarFuncionamento() {
        return true;
    }

    @Override
    public String retornarTipo() {
        return "Sensor de Radiação";
    }
}
