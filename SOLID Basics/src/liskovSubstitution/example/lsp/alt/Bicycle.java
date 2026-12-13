package liskovSubstitution.example.lsp.alt;


public class Bicycle implements Transport {
    @Override
    public void move() {
        System.out.println("Moviendose en bicicleta...");
    }
}
