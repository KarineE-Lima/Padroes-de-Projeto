package comportamentais.memento.ex01;

import java.util.Stack;

public class HistoricoEditor {
    private Stack<Memento> mementos;
    public HistoricoEditor(){
        mementos = new Stack<>();
    }
    void registrar(Memento m){
        mementos.push(m);
    }
    Memento desfazer(){
        return mementos.pop();
    }

}
