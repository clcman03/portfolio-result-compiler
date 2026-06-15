public class Ticker{
    String name;
    int[][] decision;
    double[] price;

    Ticker(String aName, int weekCount){
        this.name = aName;
        this.decision = new int[20][weekCount];
        this.price = new double[weekCount];
    }

    
}