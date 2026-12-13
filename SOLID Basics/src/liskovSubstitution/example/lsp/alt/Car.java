package liskovSubstitution.example.lsp.alt;

public class Car implements Transport {

    @Override
    public void move() {
        System.out.println("Movendo-se de carro...");
    }
}