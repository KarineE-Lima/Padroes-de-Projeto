package comportamentais.strategy.ex01;

public class FreteExpresso implements FreteStrategy{
    @Override
    public double calcular(double pesoKg, double distanciaKm) {
        return 15 + 2.5 * pesoKg + 0.3 * distanciaKm;
    }
}
