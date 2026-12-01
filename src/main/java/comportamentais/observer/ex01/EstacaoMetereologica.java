package comportamentais.observer.ex01;

import java.util.ArrayList;
import java.util.List;

public class EstacaoMetereologica {
    private List<ObservadorClima> observadores;
    private double temperatura;
    private double umidade;
    public EstacaoMetereologica(){
        this.observadores = new ArrayList<>();
    }
    public void adicionarObservador(ObservadorClima observador){
        this.observadores.add(observador);
    }
    public void removerObservador(ObservadorClima observador){
        this.observadores.remove(observador);
    }
    private void notificarObservadores(){
        for (ObservadorClima o: observadores){
            o.atualizar(this.temperatura, this.umidade);
        }
    }
    public void setMedicoes(double temperatura, double umidade){
        this.temperatura = temperatura;
        this.umidade = umidade;
        notificarObservadores();
    }
}
