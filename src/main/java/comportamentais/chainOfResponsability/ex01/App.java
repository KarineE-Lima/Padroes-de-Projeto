package comportamentais.chainOfResponsability.ex01;

public class App {
    public static void main(String[] args) {
        Requisicao req1 = new Requisicao(true, "125.074.854/22", "{'produto': 'mesa'}", "dmmckmckdcdnjcisnxajxnxnnx");
        FiltroSeguranca filtroSeguranca1 = new FiltroBloqueioIP();
        filtroSeguranca1.encadear(new FiltroAutenticacao()).encadear(new FiltroAutorizacaoAdmin());

        FiltroSeguranca filtroSeguranca2 = new FiltroBloqueioIP();
        filtroSeguranca2.encadear(new FiltroAutenticacao());
        filtroSeguranca2.processar(req1);
        filtroSeguranca1.processar(req1);

    }
}
