package comportamentais.templateMethod.ex01;

import java.util.List;

public class App {
    public static void main(String[] args) {
        GeradorRelatorio relatorioCSV = new RelatorioCSV();
        System.out.println(relatorioCSV.gerar(List.of("p1, 27.90", "p2, 89.90")));
        GeradorRelatorio relatorioJuridico = new RelatorioJuridicoPDF();
        System.out.println(relatorioJuridico.gerar(List.of("Onde termina o diálogo, começa a lei; onde a lei falha, exige-se justiça.",
                "O Direito não é feito apenas de códigos, mas da coragem de fazê-los valer.",
                "Mais do que interpretar leis, a advocacia traduz direitos em dignidade.")));
    }
}
