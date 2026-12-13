package liskovSubstitution.example.nolsp;


public class RectangleNoLSP {
    protected int width;
    protected int height;

    public void setWidth(int width) {
        this.width = width;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    private int calculateArea() {
        return width * height;
    }

    public int getArea() {
        return calculateArea();
    }
}
