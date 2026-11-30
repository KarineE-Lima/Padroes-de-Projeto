package comportamentais.templateMethod.ex01;

import java.util.List;

public class RelatorioCSV extends GeradorRelatorio{
    @Override
    protected String coletarCabecalho() {
        return "ID,VALOR";
    }

    @Override
    protected String formatarCorpo(List<String> dados) {
        StringBuilder corpo = new StringBuilder();
        for (String d: dados){
            corpo.append(d).append(";");
        }
        return corpo.toString();
    }
}
