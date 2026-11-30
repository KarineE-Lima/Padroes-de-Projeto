package comportamentais.state.ex03;

public abstract class Estado {
    protected OrdemServico ordemServico;
    public Estado(OrdemServico ordemServico){
        this.ordemServico = ordemServico;
    }
    public void atribuirTecnico(String tecnico) throws OperacaoInvalidaException {
        throw new OperacaoInvalidaException();
    };

    public void orcamentar(double valor) throws OperacaoInvalidaException {
        throw new OperacaoInvalidaException();
    };

    public  void iniciarExecucao()throws OperacaoInvalidaException {
        throw new OperacaoInvalidaException();
    };

    public  void concluir()throws OperacaoInvalidaException {
        throw new OperacaoInvalidaException();
    };

    public  void cancelar()throws OperacaoInvalidaException {
        System.out.println("Cancelando...");
        ordemServico.setEstado(new Cancelada(ordemServico));
    };
}
