package comportamentais.observer.ex01;

public class DisplayCondicoesAtuais implements ObservadorClima{

    @Override
    public void atualizar(double temperatura, double umidade) {
        System.out.println("Condições Atuais: " + temperatura + "°C e " + umidade + "% de umidade");
    }
}
