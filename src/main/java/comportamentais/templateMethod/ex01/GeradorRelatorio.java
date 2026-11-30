package comportamentais.templateMethod.ex01;

import java.util.List;

public abstract class GeradorRelatorio {
    public final String gerar(List<String> dados){
        String relatorio = coletarCabecalho() + "\n";
        relatorio += formatarCorpo(dados) + "\n";
        relatorio += adicionarAssinaturaDigital() + "\n";
        relatorio += coletarRodape();
        return relatorio;
    }
    protected abstract String coletarCabecalho();
    protected abstract String formatarCorpo(List<String> dados);
    protected String adicionarAssinaturaDigital(){
        return "";
    }
    protected final String coletarRodape(){
        return "--- Gerado pelo Sistema IFBA ---";
    }
}
