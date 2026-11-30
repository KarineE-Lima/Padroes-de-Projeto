package comportamentais.state.ex02;

public class Publicado implements EstadoDocumento{
    private static EstadoDocumento estado;
    private Publicado(){}
    @Override
    public boolean editarConteudo() {
        return false;
    }

    @Override
    public EstadoDocumento avancarEtapa(boolean usuarioAdmin) {
        System.out.println("Documento finalizado!");
        return this;
    }
    public static EstadoDocumento getInstance(){
        if (estado == null)
            estado = new Publicado();
        return estado;
    }
}
