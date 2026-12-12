package comportamentais.observer.ex03;

public class MedidorTensao extends SensorSubject{
    private double tensaoAtual;

    public MedidorTensao(String id) {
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
    public void registrarLeitura(double tensao){
        this.tensaoAtual = tensao;
        this.notificarObservadores();
    }

    public double getTensaoAtual() {
        return tensaoAtual;
    }
}
