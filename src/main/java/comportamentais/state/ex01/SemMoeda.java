package comportamentais.state.ex01;

public class SemMoeda extends EstadoMaquinaBebidas{
    public SemMoeda(MaquinaBebidas maquinaBebidas) {
        super(maquinaBebidas);
    }

    @Override
    public void inserirMoeda() {
        System.out.println("Mudando o estado de 'Sem Moeda' para 'Com Moeda'...");
        maquinaBebidas.setEstado(new ComMoeda(maquinaBebidas));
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
        throw new RuntimeException("Operação não permitida.");
    }
}
