package comportamentais.mediator.ex03;

import comportamentais.mediator.ex03.observer.EventoEmbarque;
import comportamentais.mediator.ex03.observer.ObservadorAeroporto;

import java.util.ArrayList;
import java.util.List;

public class ControladorPortao implements PortaoMediator{
    private String codigoVoo;
    private BotoeiraComissario botoeira;
    private CatracaEmbarque catraca;
    private PainelEletronicoPortao painel;
    private List<ObservadorAeroporto> observadores;

    public ControladorPortao(String codigoVoo) {
        this.codigoVoo = codigoVoo;
        this.botoeira = new BotoeiraComissario(this);
        this.catraca = new CatracaEmbarque(this);
        this.painel = new PainelEletronicoPortao(this);
        this.observadores = new ArrayList<>();
    }

    @Override
    public void notificar(DispositivoPortao remetente, String acao) {
        String mensagem = "";
        EventoEmbarque eventoEmbarque = null;
        if(remetente == botoeira && acao.equals("ABRIR")){
            catraca.setTravada(false);
            mensagem = "Embarque Aberto - Voo " + codigoVoo;
            eventoEmbarque = EventoEmbarque.EMBARQUE_INICIADO;

        } if (remetente == catraca && acao.equals("PASSAGEIRO_PASSOU")){
            mensagem = "Embarcando Voo " + codigoVoo + " | Total: " + catraca.getPassageirosEmbarcados();
            eventoEmbarque = EventoEmbarque.PASSAGEIRO_EMBARCOU;
        } if (remetente == botoeira && acao.equals("ENCERRAR")){
            catraca.setTravada(true);
            mensagem = "Voo " + codigoVoo + " Encerrado";
            eventoEmbarque = EventoEmbarque.EMBARQUE_ENCERRADO;
        }
        painel.atualizarMensagem(mensagem);
        for (ObservadorAeroporto o: observadores){
            o.onEventoEmbarque(eventoEmbarque, codigoVoo, catraca.getPassageirosEmbarcados());
        }


    }

    @Override
    public void adicionarObservador(ObservadorAeroporto obs) {
        this.observadores.add(obs);
    }

    @Override
    public void removerObservador(ObservadorAeroporto obs) {
        this.observadores.remove(obs);
    }

    public BotoeiraComissario getBotoeira() {
        return botoeira;
    }

    public CatracaEmbarque getCatraca() {
        return catraca;
    }

    public String getCodigoVoo() {
        return codigoVoo;
    }

    public PainelEletronicoPortao getPainel() {
        return painel;
    }
}
