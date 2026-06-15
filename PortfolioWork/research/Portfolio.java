package research;

public class Portfolio{
    Ticker ticker;
    double runningProfit;
    double sharesHeld;
    double currentWeight = 100.0;

    Portfolio(Ticker aTicker){
        ticker = aTicker;
        runningProfit = 0;
        sharesHeld = 0;
    }

    public double computeReturns(){
        for(int i = 0; i < ticker.price.length; i++){
            if(ticker.decision[i] == -1){
                if (sharesHeld > 0){
                    if(sharesHeld * ticker.price[i] < currentWeight){
                        runningProfit += sharesHeld * ticker.price[i];
                        sharesHeld = 0;
                    }
                }
            } else if (ticker.decision[i] == 1){
                sharesHeld += (currentWeight / ticker.price[i]);
                runningProfit -= currentWeight;
            } else {
                System.out.println("Missing week at week: " + i);
            }
        }

        runningProfit += sharesHeld * ticker.price[ticker.price.length - 1];

        return runningProfit;
    }

}