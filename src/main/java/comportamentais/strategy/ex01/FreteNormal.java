package comportamentais.strategy.ex01;

public class FreteNormal implements FreteStrategy{
    @Override
    public double calcular(double pesoKg, double distanciaKm) {
        return 5.00 + 1.20 * pesoKg + 0.10 * distanciaKm;
    }
}
