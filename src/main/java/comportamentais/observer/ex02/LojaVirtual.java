package comportamentais.observer.ex02;

import java.util.*;

public class LojaVirtual {
    private Map<TipoEvento, List<AssinanteLoja>> assinantes;
    private String ultimoProdutoPromocao;
    private double percentualDesconto;
    private String produtoEmEstoque;
    public LojaVirtual(){
        this.assinantes = new HashMap<>();
        Arrays.stream(TipoEvento.values()).forEach(evento -> assinantes.put(evento, new ArrayList<>()));
    }
    public void inscrever(TipoEvento evento, AssinanteLoja assinante){
        assinantes.get(evento).add(assinante);
    }
    public void remover(TipoEvento evento, AssinanteLoja assinante){
        assinantes.get(evento).remove(assinante);
    }
    public void lancarPromocao(String produto, double desconto){
        this.ultimoProdutoPromocao = produto;
        this.percentualDesconto = desconto;
        notificar(TipoEvento.PROMOCAO);
    }
    public void reporEstoque(String produto){
        this.produtoEmEstoque = produto;
        notificar(TipoEvento.ESTOQUE_REPOSTO);
    }
    private void notificar(TipoEvento evento){
        List<AssinanteLoja> notificados = assinantes.get(evento);
        for(AssinanteLoja a : notificados)
            a.receberNotificacao(evento, this);
    }

    public double getPercentualDesconto() {
        return percentualDesconto;
    }

    public String getProdutoEmEstoque() {
        return produtoEmEstoque;
    }

    public String getUltimoProdutoPromocao() {
        return ultimoProdutoPromocao;
    }
}
