package comportamentais.mediator.ex03;

public abstract class DispositivoPortao {
    protected PortaoMediator portaoMediator;
    public DispositivoPortao(PortaoMediator portaoMediator){
        this.portaoMediator = portaoMediator;
    }
}
