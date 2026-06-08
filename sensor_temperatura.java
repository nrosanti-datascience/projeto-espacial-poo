import java.util.Random;

public class sensor_temperatura implements sensor {
    private Random random;

    public sensor_temperatura() {
        this.random = new Random();
    }

    @Override
    public double lerValor() {
        return -50 + (200 * random.nextDouble());
    }

    @Override
    public boolean verificarFuncionamento() {
        // aqui eu deixei sempre true, tipo "tá funcionando"
        return true;
    }

    @Override
    public String retornarTipo() {
        return "Sensor de Temperatura";
    }
}
