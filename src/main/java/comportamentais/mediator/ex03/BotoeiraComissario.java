package comportamentais.mediator.ex03;

public class BotoeiraComissario extends DispositivoPortao{
    boolean embarqueAberto;
    public BotoeiraComissario(PortaoMediator portaoMediator) {
        super(portaoMediator);
        this.embarqueAberto = false;
    }
    public void abrirEmbarque(){
        if(!embarqueAberto){
            this.embarqueAberto = true;
            portaoMediator.notificar(this, "ABRIR");
        }
    }
    public void encerrarEmbarque(){
        if(embarqueAberto){
            embarqueAberto = false;
            portaoMediator.notificar(this, "ENCERRAR");
        }
    }
    
}
