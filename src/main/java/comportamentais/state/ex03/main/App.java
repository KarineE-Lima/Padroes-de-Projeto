package comportamentais.state.ex03.main;

import comportamentais.state.ex03.OrdemServico;

public class App {
    public static void main(String[] args) {
        try {
            OrdemServico ordemServico1 =new OrdemServico("Ordem1", "Conserto de porta.");
            ordemServico1.atribuirTecnico("Sergio Monteiro");
            ordemServico1.orcamentar(100);
            ordemServico1.iniciarExecucao();
            ordemServico1.concluir();
            OrdemServico ordemServico2 = new OrdemServico("Ordem2", "Instalação de Ar Condicionado");
            ordemServico2.concluir();
            OrdemServico ordemServico3 = new OrdemServico("Ordem3", "");
            ordemServico3.atribuirTecnico("Armando");
            ordemServico3.atribuirTecnico("José");
            ordemServico3.concluir();
        } catch (Exception e){
            System.err.println(e.getMessage());
        }

    }
}
