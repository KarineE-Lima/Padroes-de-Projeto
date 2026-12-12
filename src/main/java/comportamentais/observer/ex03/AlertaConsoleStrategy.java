package comportamentais.observer.ex03;

public class AlertaConsoleStrategy implements CanalAlertaStrategy{
    @Override
    public void enviarAlerta(String origemId, String mensagem) {
        System.out.println("[CONSOLE - " + origemId + "] " + mensagem);
    }
}
