package comportamentais.templateMethod.ex01;

import java.util.List;

public class RelatorioJuridicoPDF extends GeradorRelatorio{
    @Override
    protected String coletarCabecalho() {
        return "[DOCUMENTO OFICIAL]";
    }

    @Override
    protected String formatarCorpo(List<String> dados) {
        StringBuilder corpo = new StringBuilder();
        int i = 1;
        for (String d: dados){
            corpo.append(i + ". ").append(d + "\n");
            i++;
        }
        return corpo.toString();
    }
    @Override
    protected String adicionarAssinaturaDigital(){
        return "Assinado digitalmente via ICP-Brasil";
    }
}
