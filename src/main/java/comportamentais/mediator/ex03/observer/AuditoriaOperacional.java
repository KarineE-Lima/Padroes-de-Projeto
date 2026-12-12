package comportamentais.mediator.ex03.observer;

public class AuditoriaOperacional implements ObservadorAeroporto{
    @Override
    public void onEventoEmbarque(EventoEmbarque evento, String codigoVoo, int totalEmbarcados) {
        System.out.println("[AUDITORIA] Evento " + evento.name() + " no voo " + codigoVoo + "(Total: " + totalEmbarcados + ").");
    }
}
