package comportamentais.chainOfResponsability.ex01;

public class FiltroAutorizacaoAdmin extends FiltroSeguranca{
    @Override
    protected void validar(Requisicao req) throws SecurityException {
        if(!req.isAdmin())
            throw new SecurityException("Acesso negado: requer admin");
        System.out.println("Bem Vindo Admin!");
    }
}
