package comportamentais.state.ex03;

public class Aberta extends Estado{
    public Aberta(OrdemServico ordemServico) {
        super(ordemServico);
    }

    @Override
    public void atribuirTecnico(String tecnico) {
        ordemServico.setTecnicoResponsavel(tecnico);
        System.out.println("[Aberta] Técnico " + tecnico + " atribuído! Migrando para Análise...");
        ordemServico.setEstado(new EmAnalise(ordemServico));
    }
    @Override
    public void orcamentar(double valor) throws OperacaoInvalidaException {
        throw new OperacaoInvalidaException("Atribua um técnico antes de orçar");
    };

}
