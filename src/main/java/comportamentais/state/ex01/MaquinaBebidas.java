package comportamentais.state.ex01;

public class MaquinaBebidas {
    private EstadoMaquinaBebidas estado;
    private int quantidade;
    public MaquinaBebidas(int quantidade){
        this.quantidade = quantidade;
        if (quantidade <= 0){
            this.estado = new Esgotado(this);
        } else {
            this.estado = new SemMoeda(this);
        }
    }
    public void inserirMoeda(){
        estado.inserirMoeda();
    }
    public void ejetarMoeda(){
        estado.ejetarMoeda();
    }
    public void acionarAlavanca(){
        estado.acionarAlavanca();
    }
    public void dispensar(){
        estado.dispensar();
    }
    void setEstado(EstadoMaquinaBebidas estado){
        this.estado = estado;
    }

    public int getQuantidade() {
        return quantidade;
    }

    void decrementaQuantidade() {
        this.quantidade--;
    }
}
