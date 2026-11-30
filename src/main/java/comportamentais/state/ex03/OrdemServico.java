package comportamentais.state.ex03;

public class OrdemServico {
    private String id;
    private String descricao;
    private String tecnicoResponsavel;
    private double valorOrcamento;
    private Estado estado;
    public OrdemServico(String id, String descricao){
        this.estado = new Aberta(this);
        this.tecnicoResponsavel = null;
        this.valorOrcamento = 0.0;
        this.descricao = descricao;
        this.id = id;
    }
    public void atribuirTecnico(String tecnico)throws OperacaoInvalidaException{
        try{
            estado.atribuirTecnico(tecnico);
        }catch (OperacaoInvalidaException e){
            throw e;
        }
    }

    public String getDescricao() {
        return descricao;
    }

    public Estado getEstado() {
        return estado;
    }

    public String getId() {
        return id;
    }

    public String getTecnicoResponsavel() {
        return tecnicoResponsavel;
    }

    public double getValorOrcamento() {
        return valorOrcamento;
    }

    public void orcamentar(double valor)throws OperacaoInvalidaException{
        try{
            estado.orcamentar(valor);
        }catch (OperacaoInvalidaException e){
            throw e;
        }
    }

    public void iniciarExecucao()throws OperacaoInvalidaException{
        try{
            estado.iniciarExecucao();
        }catch (OperacaoInvalidaException e){
            throw e;
        }
    }

    public void concluir()throws OperacaoInvalidaException{
        try{
            estado.concluir();
        }catch (OperacaoInvalidaException e){
            throw e;
        }
    }

    public void cancelar() throws OperacaoInvalidaException{
        try{
            estado.cancelar();
        }catch (OperacaoInvalidaException e){
            throw e;
        }
    }

    void setEstado(Estado estado) {
        this.estado = estado;
    }

    void setTecnicoResponsavel(String tecnicoResponsavel) {
        this.tecnicoResponsavel = tecnicoResponsavel;
    }

    void setValorOrcamento(double valorOrcamento) {
        this.valorOrcamento = valorOrcamento;
    }
}
