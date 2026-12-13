package interfaceSegregation.practice.isp;

public class Television implements Volume {

    @Override
    public void volumeUp() {
        System.out.println("Aumentar volume da TV");
    }

    @Override
    public void volumeDown() {
        System.out.println("Diminuir volume da TV");
    }
}