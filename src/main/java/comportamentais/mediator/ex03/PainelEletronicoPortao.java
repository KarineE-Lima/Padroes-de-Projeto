package comportamentais.mediator.ex03;

public class PainelEletronicoPortao extends DispositivoPortao {
    private String mensagemAtual;
    public PainelEletronicoPortao(PortaoMediator portaoMediator){
        super(portaoMediator);
        this.mensagemAtual = "Portão Fechado";
    }
    void atualizarMensagem(String novaMensagem){
        this.mensagemAtual = novaMensagem;
        System.out.println("[PAINEL] " + novaMensagem);
    }
}
