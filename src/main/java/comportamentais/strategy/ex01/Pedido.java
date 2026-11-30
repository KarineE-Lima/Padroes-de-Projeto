package comportamentais.strategy.ex01;
// contexto
public class Pedido {
    private double valorProdutos;
    private double pesoKg;
    private double distanciaKm;
    private FreteStrategy freteStrategy;
    private ImpostoStrategy impostoStrategy;

    public Pedido(double distanciaKm, FreteStrategy freteStrategy, ImpostoStrategy impostoStrategy, double pesoKg, double valorProdutos) {
        this.distanciaKm = distanciaKm;
        this.freteStrategy = freteStrategy;
        this.impostoStrategy = impostoStrategy;
        this.pesoKg = pesoKg;
        this.valorProdutos = valorProdutos;
    }

    public void setFreteStrategy(FreteStrategy freteStrategy){
        this.freteStrategy = freteStrategy;
    }
    public void setImpostoStrategy(ImpostoStrategy impostoStrategy){
        this.impostoStrategy = impostoStrategy;
    }
    public double calcularTotal(){
        return valorProdutos + getValorFrete() + getValorImposto();
    }

    public double getDistanciaKm() {
        return distanciaKm;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public double getValorProdutos() {
        return valorProdutos;
    }
    public double getValorFrete(){
        return freteStrategy.calcular(pesoKg, distanciaKm);
    }
    public double getValorImposto(){
        return impostoStrategy.calcular(this);
    }
}
