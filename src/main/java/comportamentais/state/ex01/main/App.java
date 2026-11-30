package comportamentais.state.ex01.main;

import comportamentais.state.ex01.MaquinaBebidas;

public class App {
    public static void main(String[] args) {
        MaquinaBebidas maquinaBebidas = new MaquinaBebidas(10);
        maquinaBebidas.inserirMoeda();
        maquinaBebidas.acionarAlavanca();
        maquinaBebidas.dispensar();
        maquinaBebidas.inserirMoeda();
    }
}
