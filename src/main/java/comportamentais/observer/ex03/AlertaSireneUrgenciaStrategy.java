package comportamentais.observer.ex03;

public class AlertaSireneUrgenciaStrategy implements CanalAlertaStrategy{
    @Override
    public void enviarAlerta(String origemId, String mensagem) {
        System.out.println("[SIRENE URGENTE - " +origemId+ "] " + mensagem + "!!!");
    }
}
