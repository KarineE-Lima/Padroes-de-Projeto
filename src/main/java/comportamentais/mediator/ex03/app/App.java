package comportamentais.mediator.ex03.app;


import comportamentais.mediator.ex03.ControladorPortao;
import comportamentais.mediator.ex03.observer.AuditoriaOperacional;
import comportamentais.mediator.ex03.observer.SistemaBagagens;

public class App {
    public static void main(String[] args) {
        ControladorPortao controladorPortao = new ControladorPortao("SSA-2042");
        SistemaBagagens sistemaBagagens = new SistemaBagagens();
        AuditoriaOperacional auditoriaOperacional = new AuditoriaOperacional();
        controladorPortao.adicionarObservador(sistemaBagagens);
        controladorPortao.adicionarObservador(auditoriaOperacional);
        controladorPortao.getCatraca().passarPassageiro();
        controladorPortao.getBotoeira().abrirEmbarque();
        controladorPortao.getCatraca().passarPassageiro();
        controladorPortao.getCatraca().passarPassageiro();
        controladorPortao.getBotoeira().encerrarEmbarque();
        controladorPortao.getCatraca().passarPassageiro();
    }
}
