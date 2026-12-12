package comportamentais.observer.ex03;

public class App {
    public static void main(String[] args) {
        SensorTemperatura sensorTemperatura1 = new SensorTemperatura("TRANSF-01");
        SensorTemperatura sensorTemperatura2 = new SensorTemperatura("TRANSF-02");
        MedidorTensao medidorTensao = new MedidorTensao("REDE-GERAL");
        CentralMonitoramento centralMonitoramento = new CentralMonitoramento(new AlertaConsoleStrategy());
        sensorTemperatura1.adicionarObservador(centralMonitoramento);
        sensorTemperatura2.adicionarObservador(centralMonitoramento);
        medidorTensao.adicionarObservador(centralMonitoramento);
        sensorTemperatura1.registrarLeitura(78);
        sensorTemperatura2.registrarLeitura(84);
        medidorTensao.registrarLeitura(18);
        centralMonitoramento.setCanalAlertaStrategy(new AlertaSireneUrgenciaStrategy());
        sensorTemperatura2.registrarLeitura(94);
        medidorTensao.registrarLeitura(192);
    }
}
