package comportamentais.mediator.ex01;

public abstract class Aeronave {
    protected TorreMediator torre;
    protected String prefixo;
    public Aeronave(TorreMediator torre, String prefixo){
        this.torre = torre;
        this.prefixo = prefixo;
        this.torre.registrarAeronave(this);
    }
    public void pedirAutorizacaoPouso(){
        torre.solicitarPouso(this);
    }
    public void liberarPista(){
        torre.notificarPistaLivre(this);
    }
    public abstract void receberMensagem(String msg);

}
