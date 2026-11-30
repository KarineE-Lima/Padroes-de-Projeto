package comportamentais.state.ex02;

public class Documento {
    private EstadoDocumento estado;
    private String conteudo;
    public Documento(){
        this.estado = Rascunho.getInstance();
    }
    public void editarConteudo(String conteudo){
        if(estado.editarConteudo()){
            this.conteudo = conteudo;
        } else {
            throw new RuntimeException();
        }
    }
    public void avancarEtapa(boolean usuarioAdmin){

        this.estado = estado.avancarEtapa(usuarioAdmin);
    }

}
