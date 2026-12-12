package comportamentais.observer.ex03;

public interface CanalAlertaStrategy {
    void enviarAlerta(String origemId, String mensagem);
}
