package comportamentais.mediator.ex03;

import comportamentais.mediator.ex03.observer.ObservadorAeroporto;

public interface PortaoMediator {
    void notificar(DispositivoPortao remetente, String acao);
    void adicionarObservador(ObservadorAeroporto obs);
    void removerObservador(ObservadorAeroporto obs);
}
