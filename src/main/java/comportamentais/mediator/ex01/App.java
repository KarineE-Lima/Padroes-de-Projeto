package comportamentais.mediator.ex01;

import java.util.List;

public class App {
    public static void main(String[] args) {
        TorreControleImpl torreControle = new TorreControleImpl();
        List<Aeronave> aeronaves = List.of(new AviaoComercial(torreControle, "Aeronave-01"), new Helicoptero(torreControle, "Aeronave-02"), new AviaoComercial(torreControle, "Aeronave-03"));
        aeronaves.get(0).pedirAutorizacaoPouso();
        aeronaves.get(2).pedirAutorizacaoPouso();
        aeronaves.get(0).liberarPista();
    }
}
