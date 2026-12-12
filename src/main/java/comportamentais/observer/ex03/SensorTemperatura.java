package comportamentais.observer.ex03;

public class SensorTemperatura extends SensorSubject{
    private double temperaturaAtual;

    public SensorTemperatura(String id) {
        super(id);
    }

    @Override
    public void adicionarObservador(ObservadorSensor obs) {
        if(!super.observadores.contains(obs))
            super.observadores.add(obs);
    }

    @Override
    public void removerObservador(ObservadorSensor obs) {
        super.observadores.remove(obs);
    }

    @Override
    protected void notificarObservadores() {
        for (ObservadorSensor o: observadores)
            o.atualizar(this);
    }
    public void registrarLeitura(double temperatura){
        this.temperaturaAtual = temperatura;
        this.notificarObservadores();
    }

    public double getTemperaturaAtual() {
        return temperaturaAtual;
    }
}
