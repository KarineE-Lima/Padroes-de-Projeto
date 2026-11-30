package comportamentais.chainOfResponsability.ex01;

public class FiltroAutenticacao extends FiltroSeguranca{
    @Override
    protected void validar(Requisicao req) throws SecurityException {
        if (req.getToken() == null || req.getToken().isEmpty())
            throw new SecurityException("Token ausente!");
        System.out.println("Autenticado!");
    }
}
