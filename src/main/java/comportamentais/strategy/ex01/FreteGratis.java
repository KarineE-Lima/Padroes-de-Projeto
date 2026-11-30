package comportamentais.strategy.ex01;

public class FreteGratis implements FreteStrategy{
    @Override
    public double calcular(double pesoKg, double distanciaKm) {
        return 0;
    }
}
