package interfaceSegregation.practice.isp;

public class SmartTelevision implements Volume, SmartTv {

    @Override
    public void volumeUp() {
        System.out.println("Aumentar volume da Smart TV");
    }

    @Override
    public void volumeDown() {
        System.out.println("Diminuir volume da Smart TV");
    }

    @Override
    public void showApps() {
        System.out.println("Carregar Netflix, YouTube...");
    }
}