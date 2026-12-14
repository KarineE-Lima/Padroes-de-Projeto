package comportamentais.memento.ex02;

import java.util.HashMap;
import java.util.Map;

public class GerenciadorSaves {
    private Map<String, SaveMemento> saves;
    public GerenciadorSaves(){
        this.saves = new HashMap<>();
    }
    public void salvarCheckPoint(String nome, SaveMemento save){
        saves.put(nome, save);
    }
    public SaveMemento obterCheckpoint(String nome){
        return saves.get(nome);
    }
}
