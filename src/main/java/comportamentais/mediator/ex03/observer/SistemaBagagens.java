package comportamentais.mediator.ex03.observer;

public class SistemaBagagens implements ObservadorAeroporto{
    @Override
    public void onEventoEmbarque(EventoEmbarque evento, String codigoVoo, int totalEmbarcados) {
        if(evento.equals(EventoEmbarque.EMBARQUE_ENCERRADO)){
            System.out.println("[BAGAGENS] Fechando porão do voo" +  codigoVoo +" com " + totalEmbarcados + " malas conferidas.");
        }
    }
}
