package comportamentais.memento.ex01;

public class App {
    public static void main(String[] args) {
        EditorTexto editorTexto = new EditorTexto();
        HistoricoEditor historico = new HistoricoEditor();
        historico.registrar(editorTexto.salvar());
        editorTexto.escrever("Eu tô ferrada!");
        historico.registrar(editorTexto.salvar());
        editorTexto.escrever(" Tô com sono!");
        historico.registrar(editorTexto.salvar());
        editorTexto.escrever(" Eu quero dormir!!!!!!");
        System.out.println(editorTexto.toString());
        editorTexto.restaurar(historico.desfazer());
        System.out.println(editorTexto.toString());
        editorTexto.restaurar(historico.desfazer());
        System.out.println(editorTexto.toString());
    }
}
