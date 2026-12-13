package liskovSubstitution.example.nolsp;


public class PentagonNoLSP extends RectangleNoLSP {
    public void setMeasurement(int a) {
        super.setHeight(a);
        super.setWidth(a);
    }
}
