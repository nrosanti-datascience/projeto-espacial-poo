// Classe abstrata que vai ser a base dos componentes da nave
public abstract class componente_espacial {
    protected int id;
    protected String nome;
    protected boolean status;
    protected double temperatura;

// construtor pra iniciar os valores    
    public componente_espacial(int id, String nome, double temperatura) {
        this.id = id;
        this.nome = nome;
        this.temperatura = temperatura;
        this.status = false; 
    }

// ligar componente    
    public void ligar() {
        status = true;
        System.out.println(nome + " ligado.");
    }

// desligar componente    
    public void desligar() {
        status = false;
        System.out.println(nome + " desligado.");
    }

// cada componente do seu jeito     
    public abstract void verificarStatus();
}
