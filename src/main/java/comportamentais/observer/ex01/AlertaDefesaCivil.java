package comportamentais.observer.ex01;

public class AlertaDefesaCivil implements ObservadorClima{
    @Override
    public void atualizar(double temperatura, double umidade) {
        if(temperatura > 38)
            System.out.println("ALERTA DE CALOR EXTREMO!");
    }
}
