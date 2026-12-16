package comportamentais.command.ex01;

public class ArCondicionado {
    private int temperatura;
    public ArCondicionado(){
        this.temperatura = 24;
    }

    public int getTemperatura() {
        return temperatura;
    }

    public void setTemperatura(int novaTemperatura) {
        this.temperatura = novaTemperatura;
    }
}
