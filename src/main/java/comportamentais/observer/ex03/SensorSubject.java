package comportamentais.observer.ex03;

import java.util.ArrayList;
import java.util.List;

public abstract class SensorSubject {
    private String id;
    protected List<ObservadorSensor> observadores;

    public SensorSubject(String id){
        this.id = id;
        this.observadores = new ArrayList<>();
    }
    public abstract void adicionarObservador(ObservadorSensor obs);
    public abstract void removerObservador(ObservadorSensor obs);
    protected abstract void notificarObservadores();
    public String getId(){
        return id;
    }
}
