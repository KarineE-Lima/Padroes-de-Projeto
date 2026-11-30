package comportamentais.state.ex03;

public class Concluida extends Estado{
    public Concluida(OrdemServico ordemServico) {
        super(ordemServico);
    }
    public  void cancelar()throws OperacaoInvalidaException {
        throw new OperacaoInvalidaException("Ordem já concluída não pode ser cancelada");
    };
}
