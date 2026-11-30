package comportamentais.state.ex01;

public class Vendendo extends EstadoMaquinaBebidas{
    public Vendendo(MaquinaBebidas maquinaBebidas) {
        super(maquinaBebidas);
    }

    @Override
    public void inserirMoeda() {
        throw new RuntimeException("Operação não permitida.");
    }

    @Override
    public void ejetarMoeda() {
        throw new RuntimeException("Operação não permitida.");
    }

    @Override
    public void acionarAlavanca() {
        throw new RuntimeException("Operação não permitida.");
    }

    @Override
    public void dispensar() {
        System.out.println("Aqui sua bebida!");
        maquinaBebidas.decrementaQuantidade();
        if (maquinaBebidas.getQuantidade() > 0)
            maquinaBebidas.setEstado(new SemMoeda(maquinaBebidas));
        else
            maquinaBebidas.setEstado(new Esgotado(maquinaBebidas));
    }
}
