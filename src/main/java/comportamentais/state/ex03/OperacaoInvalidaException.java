package comportamentais.state.ex03;

public class OperacaoInvalidaException extends Exception{
    public OperacaoInvalidaException(String message){
        super(message);
    }
    public OperacaoInvalidaException(){
        super("Operação Inválida para essa etapa!");
    }
}
