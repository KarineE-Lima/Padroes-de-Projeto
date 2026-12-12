package comportamentais.mediator.ex01;

import java.util.ArrayList;
import java.util.List;

public class TorreControleImpl implements TorreMediator{
    private List<Aeronave> aeronaves;
    private boolean pistaOcupada;
    public TorreControleImpl(){
        this.aeronaves = new ArrayList<>();
        this.pistaOcupada = false;
    }

    @Override
    public void registrarAeronave(Aeronave aeronave) {
        if(!this.aeronaves.contains(aeronave))
            this.aeronaves.add(aeronave);
    }

    @Override
    public void solicitarPouso(Aeronave solicitante) {
        if(!pistaOcupada){
            pistaOcupada = true;
            solicitante.receberMensagem("Pouso Autorizado!");
            for (Aeronave a: aeronaves){
                if(a != solicitante)
                    a.receberMensagem("Pista Ocupada por outra aeronave! Aguarde...");
            }
        } else {
            solicitante.receberMensagem("Pista Ocupada! Entre em órbita de espera.");
        }
    }

    @Override
    public void notificarPistaLivre(Aeronave aeronave) {
        pistaOcupada = false;
        for (Aeronave a: aeronaves){
            if (a != aeronave)
                a.receberMensagem("Pista Liberada!");
        }
    }
}
