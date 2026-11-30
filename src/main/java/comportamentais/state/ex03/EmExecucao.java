package comportamentais.state.ex03;

public class EmExecucao extends Estado{
    public EmExecucao(OrdemServico ordemServico) {
        super(ordemServico);
    }
    @Override
    public void atribuirTecnico(String tecnico) throws OperacaoInvalidaException {
        throw new OperacaoInvalidaException("Não é possível trocar técnico durante a execução.");
    };
    public  void concluir()throws OperacaoInvalidaException {
        System.out.println("Serviço concluido!");
        ordemServico.setEstado(new Concluida(ordemServico));
    };

}
