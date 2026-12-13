package interfaceSegregation.practice.noisp;

public class SmartTelevisionNoISP implements TvFunctionsNoISP {

    @Override
    public void volumeUp() {
        System.out.println("Aumentar volume da TV");
    }

    @Override
    public void volumeDown() {
        System.out.println("Diminuir volume da TV");
    }

    @Override
    public void showApps() {
        System.out.println("Carregar Netflix, YouTube...");
    }
}