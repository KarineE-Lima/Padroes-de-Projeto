package comportamentais.chainOfResponsability.ex01;

public class FiltroBloqueioIP extends FiltroSeguranca{
    @Override
    protected void validar(Requisicao req) {
        if(req.getIp().startsWith("192.168.0."))
            throw new SecurityException("IP bloqueado");
        System.out.println("IP OK!");
    }
}
