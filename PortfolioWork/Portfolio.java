public class Portfolio{
    Ticker[] tickers;
    double runningProfit[];
    double sharesHeld[][];
    double currentWeight = 500;

    Portfolio(Ticker[] aTickers){
        tickers = aTickers;
        runningProfit = new double[20];
        sharesHeld = new double[20][23];
        for(int i = 0; i < 20; i++){
            for(int j = 0; j < 23; j++){
                sharesHeld[i][j] = 0;
            }
            
        }
    }

    public double[] computeReturns_VW(double[] mktCap){
        double[] curWeights = new double[23];
        double buySum = 0;
        double sellSum = 0;
        for(int i = 0; i < 20; i++){ // i = LLM 1-20 (0-19)
            for(int j = 0; j < 200; j++){ //j = week
                buySum = 0;
                sellSum = 0;
                for(int k = 0; k < 23; k++){
                    if(tickers[k].decision[i][j] == 1){
                        buySum += mktCap[23*j + k];
                    } else if (tickers[k].decision[i][j] == -1) {
                        sellSum += mktCap[23*j + k];
                    }

                }
                for(int k = 0; k < 23; k++){
                    if(tickers[k].decision[i][j] == 1){
                        curWeights[k] = (mktCap[23*j + k] / buySum);
                    } else if (tickers[k].decision[i][j] == -1) {
                        curWeights[k] = (mktCap[23*j + k] / sellSum);
                    }
                }

                for(int k = 0; k < 23; k++){
                    if(tickers[k].decision[i][j] == 1){
                        sharesHeld[i][k] += currentWeight*curWeights[k]/tickers[k].price[j];
                        runningProfit[i] -= currentWeight*curWeights[k];
                    }
                    if(tickers[k].decision[i][j] == -1){ //attempts to divest 500 on sells
                        if(sharesHeld[i][k] > 0){
                            if(sharesHeld[i][k] > currentWeight*curWeights[k]/tickers[k].price[j]){
                                double sharesSold = currentWeight*curWeights[k]/tickers[k].price[j];
                                sharesHeld[i][k] -= sharesSold;
                                runningProfit[i] += sharesSold * tickers[k].price[j];
                            } else {
                                double sharesSold = sharesHeld[i][k];
                                sharesHeld[i][k] = 0;
                                runningProfit[i] += sharesSold * tickers[k].price[j];
                            }
                        }
                    }
                }
            }

            for(int k = 0; k < 23; k++){
                runningProfit[i] += sharesHeld[i][k] * tickers[k].price[199];
            }
        }
        
        return runningProfit;
    }

    public double[] computeReturns(){
        for(int i = 0; i < 20; i++){ // i = LLM 1-20 (0-19)
            for(int j = 0; j < 200; j++){ //j = week
                double buys = 0;
                double sells = 0;
                for(int k = 0; k < 23; k++){ //k = stock :3
                    if(tickers[k].decision[i][j] == 1){
                        buys++;
                    } else if (tickers[k].decision[i][j] == -1){
                        sells++;
                    }

                    System.out.println(tickers[k].decision[i][j]);
                }

                for(int k = 0; k < 23; k++){
                    if(buys > 0 && tickers[k].decision[i][j] == 1){
                        sharesHeld[i][k] += currentWeight/buys/tickers[k].price[j];
                        runningProfit[i] -= currentWeight/buys;
                    }
                    if(sells > 0 && tickers[k].decision[i][j] == -1){ //attempts to divest 500 on sells
                        if(sharesHeld[i][k] > 0){
                            if(sharesHeld[i][k] > currentWeight/sells/tickers[k].price[j]){
                                double sharesSold = currentWeight/sells/tickers[k].price[j];
                                sharesHeld[i][k] -= sharesSold;
                                runningProfit[i] += sharesSold * tickers[k].price[j];
                            } else {
                                double sharesSold = sharesHeld[i][k];
                                sharesHeld[i][k] = 0;
                                runningProfit[i] += sharesSold * tickers[k].price[j];
                            }
                        }
                    }
                }
            }

            for(int k = 0; k < 23; k++){
                runningProfit[i] += sharesHeld[i][k] * tickers[k].price[199];
            }
        }
        
        return runningProfit;
    }
}