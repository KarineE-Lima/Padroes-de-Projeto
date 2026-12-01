package comportamentais.observer.ex01;

public class App {
    public static void main(String[] args) {
        EstacaoMetereologica estacaoMetereologica = new EstacaoMetereologica();
        DisplayCondicoesAtuais displayCondicoesAtuais = new DisplayCondicoesAtuais();
        AlertaDefesaCivil alertaDefesaCivil = new AlertaDefesaCivil();
        estacaoMetereologica.adicionarObservador(displayCondicoesAtuais);
        estacaoMetereologica.adicionarObservador(alertaDefesaCivil);
        estacaoMetereologica.setMedicoes(30.25, 20);
        estacaoMetereologica.setMedicoes(38.2, 1);
        estacaoMetereologica.removerObservador(displayCondicoesAtuais);
        estacaoMetereologica.setMedicoes(39.2, 1);
    }
}
