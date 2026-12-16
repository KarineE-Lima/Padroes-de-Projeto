package comportamentais.command.ex01;

public class Luz {
    private String comodo;
    private boolean ligada;
    public Luz(String comodo){
        this.comodo = comodo;
        this.ligada = false;
    }
    public void ligar(){
        this.ligada = true;
        System.out.println("Ligando luz do cômodo " + comodo);
    }
    public void desligar(){
        this.ligada = false;
        System.out.println("Desligando luz do cômodo " + comodo);
    }
}
