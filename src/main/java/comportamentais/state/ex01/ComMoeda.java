package comportamentais.state.ex01;

public class ComMoeda extends EstadoMaquinaBebidas{
    public ComMoeda(MaquinaBebidas maquinaBebidas) {
        super(maquinaBebidas);
    }

    @Override
    public void inserirMoeda() {
        System.out.println("Já existe uma moeda!");
    }

    @Override
    public void ejetarMoeda() {
        System.out.println("Mudando o estado de 'Com Moeda' para 'Sem Moeda'...");
        maquinaBebidas.setEstado(new SemMoeda(maquinaBebidas));
    }

    @Override
    public void acionarAlavanca() {
        System.out.println("Mudando o estado de 'Com Moeda' para 'Vendendo'...");
        maquinaBebidas.setEstado(new Vendendo(maquinaBebidas));
    }

    @Override
    public void dispensar() {
        throw new RuntimeException("Operação não permitida.");
    }
}
