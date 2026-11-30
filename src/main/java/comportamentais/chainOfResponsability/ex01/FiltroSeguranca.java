package comportamentais.chainOfResponsability.ex01;

public abstract class FiltroSeguranca {
    protected FiltroSeguranca proximo;
    public FiltroSeguranca encadear(FiltroSeguranca proximo){
        this.proximo = proximo;
        return this.proximo;
    }
    protected abstract void validar(Requisicao req) throws SecurityException;
    public final void processar(Requisicao req){
        validar(req);
        if (proximo != null){
            proximo.processar(req);
        }
    }
}
