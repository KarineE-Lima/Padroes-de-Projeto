package comportamentais.state.ex01;

public class Esgotado extends EstadoMaquinaBebidas{
    public Esgotado(MaquinaBebidas maquinaBebidas) {
        super(maquinaBebidas);
    }

    @Override
    public void inserirMoeda() {
        System.out.println("Sem estoque");
    }

    @Override
    public void ejetarMoeda() {
        System.out.println("Sem estoque");
    }

    @Override
    public void acionarAlavanca() {
        System.out.println("Sem estoque");
    }

    @Override
    public void dispensar() {
        System.out.println("Sem estoque");
    }
}
