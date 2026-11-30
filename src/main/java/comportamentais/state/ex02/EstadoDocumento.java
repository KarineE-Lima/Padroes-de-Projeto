package comportamentais.state.ex02;

public interface EstadoDocumento {
    boolean editarConteudo();
    EstadoDocumento avancarEtapa(boolean usuarioAdmin);
}
