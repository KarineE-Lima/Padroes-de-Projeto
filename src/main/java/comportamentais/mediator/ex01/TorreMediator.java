package comportamentais.mediator.ex01;

public interface TorreMediator {
    void registrarAeronave(Aeronave aeronave);
    void solicitarPouso(Aeronave solicitante);
    void notificarPistaLivre(Aeronave aeronave);
}
