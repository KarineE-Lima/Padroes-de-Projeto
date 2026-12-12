package comportamentais.mediator.ex03.observer;

public interface ObservadorAeroporto {
    void onEventoEmbarque(EventoEmbarque evento, String codigoVoo, int totalEmbarcados);
}
