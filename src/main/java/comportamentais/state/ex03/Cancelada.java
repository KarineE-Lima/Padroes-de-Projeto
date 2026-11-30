package comportamentais.state.ex03;

public class Cancelada extends Estado{
    public Cancelada(OrdemServico ordemServico) {
        super(ordemServico);
    }
    public  void cancelar()throws OperacaoInvalidaException {
        throw new OperacaoInvalidaException("Ordem já está cancelada");
    };
}
