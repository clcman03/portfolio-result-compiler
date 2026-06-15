package research;

public class Ticker{
    String name;
    int[] decision;
    double[] price;

    Ticker(String aName, int weekCount){
        this.name = aName;
        this.decision = new int[weekCount];
        this.price = new double[weekCount];
    }
}