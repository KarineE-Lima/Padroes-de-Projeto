package comportamentais.state.ex03;

public class EmAnalise extends Estado{
    public EmAnalise(OrdemServico ordemServico) {
        super(ordemServico);
    }
    @Override
    public void atribuirTecnico(String tecnico) throws OperacaoInvalidaException {
        System.out.println("[Em Análise] Técnico " + tecnico + " atribuído! Migrando para Análise...");
        ordemServico.setTecnicoResponsavel(tecnico);
    };
    public void orcamentar(double valor) throws OperacaoInvalidaException {
        if(valor <= 0)
            throw new OperacaoInvalidaException("Valor inválido");
        System.out.println("Orçamento feito!");
        ordemServico.setValorOrcamento(valor);
    };

    public  void iniciarExecucao()throws OperacaoInvalidaException {
        if (ordemServico.getValorOrcamento() <= 0)
            throw new OperacaoInvalidaException("Orçamento não atribuído!");
        System.out.println("Iniciando execução do serviço...");
        ordemServico.setEstado(new EmExecucao(ordemServico));
    };
}
