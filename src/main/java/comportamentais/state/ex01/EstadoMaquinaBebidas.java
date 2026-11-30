package comportamentais.state.ex01;

public abstract class EstadoMaquinaBebidas {
    protected MaquinaBebidas maquinaBebidas;

    public EstadoMaquinaBebidas(MaquinaBebidas maquinaBebidas){
        this.maquinaBebidas = maquinaBebidas;
    }

    public abstract void inserirMoeda();
    public abstract void ejetarMoeda();
    public abstract void acionarAlavanca();
    public abstract void dispensar();
}
