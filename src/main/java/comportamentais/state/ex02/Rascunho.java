package comportamentais.state.ex02;

public class Rascunho implements EstadoDocumento{
    private static EstadoDocumento estado;
    private Rascunho(){}
    @Override
    public boolean editarConteudo() {
        return true;
    }

    @Override
    public EstadoDocumento avancarEtapa(boolean usuarioAdmin) {
        return usuarioAdmin? Publicado.getInstance() : EmRevisao.getInstance();

    }
    public static EstadoDocumento getInstance(){
        if (estado == null)
            estado = new Rascunho();
        return estado;
    }
}
