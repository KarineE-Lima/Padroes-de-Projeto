package comportamentais.state.ex02;

public class EmRevisao implements EstadoDocumento{
    private static EstadoDocumento estado;
    private EmRevisao(){}
    @Override
    public boolean editarConteudo() {
        return false;
    }

    @Override
    public EstadoDocumento avancarEtapa(boolean usuarioAdmin) {
       return usuarioAdmin? Publicado.getInstance() : this;
    }
    public static EstadoDocumento getInstance(){
        if (estado == null)
            estado = new EmRevisao();
        return estado;
    }
}
