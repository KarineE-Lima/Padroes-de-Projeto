package comportamentais.observer.ex03;

import java.util.ArrayList;
import java.util.List;

public class CentralMonitoramento implements ObservadorSensor{
    private CanalAlertaStrategy canalAlertaStrategy;
    private List<String> historicoAlerta;
    public CentralMonitoramento(CanalAlertaStrategy canalAlertaStrategy){
        this.canalAlertaStrategy = canalAlertaStrategy;
        this.historicoAlerta = new ArrayList<>();
    }

    public void setCanalAlertaStrategy(CanalAlertaStrategy canalAlertaStrategy) {
        this.canalAlertaStrategy = canalAlertaStrategy;
    }

    @Override
    public void atualizar(SensorSubject origem) {
        String alerta = "";
        if(origem instanceof SensorTemperatura sensorTemperatura){
            if(sensorTemperatura.getTemperaturaAtual() > 75)
                alerta = "Superaquecimento detectado: " +
                        sensorTemperatura.getTemperaturaAtual() + "°C";
        }
        if (origem instanceof MedidorTensao medidorTensao){
            if (medidorTensao.getTensaoAtual() < 190 || medidorTensao.getTensaoAtual() > 240)
                alerta = "Instabilidade na rede: " + medidorTensao.getTensaoAtual() + "V";
        }
        if (!alerta.trim().isEmpty()) {
            historicoAlerta.add(alerta);
            canalAlertaStrategy.enviarAlerta(origem.getId(), alerta);
        }
    }
}
