package comportamentais.mediator.ex03;

public class CatracaEmbarque extends DispositivoPortao{
    private boolean travada;
    private int passageirosEmbarcados;
    public CatracaEmbarque(PortaoMediator portaoMediator) {
        super(portaoMediator);
        this.travada = true;
        this.passageirosEmbarcados = 0;
    }
    public void passarPassageiro(){
        if(travada)
            System.out.println("Catraca travada! Aguarde liberação.");
        else{
            passageirosEmbarcados++;
            portaoMediator.notificar(this, "PASSAGEIRO_PASSOU");
        }
    }

    int getPassageirosEmbarcados() {
        return passageirosEmbarcados;
    }

    void setPassageirosEmbarcados(int passageirosEmbarcados) {
        this.passageirosEmbarcados = passageirosEmbarcados;
    }

    boolean isTravada() {
        return travada;
    }

    void setTravada(boolean travada) {
        this.travada = travada;
    }
}
