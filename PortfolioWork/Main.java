import java.io.*;
import java.util.*;

public class Main{

    //200 prompts for each company
    //row 1 = headers, row 2-201 = AMZN, then AAPL, BOFA, Broadcom, Chevron, Eli Lilly,
    //Exxon Mobil, Intel, JPM, JNJ, Mastercard, Meta, MSFT, Pfizer, Tesla,
    //Coca-Cola, Home Depot, P&G, Disney, UNH, Verizon, Visa, Walmart


    //IDEA: process for a given LLM, print returns, then load new decisions for each ticker
    public static void main(String[] args) throws FileNotFoundException{
        Ticker amzn = new Ticker("AMZN", 200);
        Ticker aapl = new Ticker("AAPL", 200);
        Ticker bac = new Ticker("BAC", 200);
        Ticker avgo = new Ticker("AVGO",200);
        Ticker cvx = new Ticker("CVX", 200);
        Ticker lly = new Ticker("LLY", 200);
        Ticker xom = new Ticker("XOM", 200);
        Ticker intc = new Ticker("INTC", 200);
        Ticker jpm = new Ticker("JPM", 200);
        Ticker jnj = new Ticker("JNJ", 200);
        Ticker ma = new Ticker("MA", 200);
        Ticker meta = new Ticker("META", 200);
        Ticker msft = new Ticker("MSFT", 200);
        Ticker pfe = new Ticker("PFE", 200);
        Ticker tsla = new Ticker("TSLA", 200);
        Ticker ko = new Ticker("KO", 200);
        Ticker hd = new Ticker("HD", 200);
        Ticker pg = new Ticker("PG", 200);
        Ticker dis = new Ticker("DIS", 200);
        Ticker unh = new Ticker("UNH", 200);
        Ticker vz = new Ticker("VZ", 200);
        Ticker v = new Ticker("V", 200);
        Ticker wmt = new Ticker("WMT", 200);

        Ticker[] orderedTickers = {amzn, aapl, bac, avgo, cvx, lly, xom, intc, jpm, jnj, ma, meta, msft, pfe, tsla, ko, hd, pg, dis, unh, vz, v, wmt};

        orderedTickers = loadData_Mithril(orderedTickers);
    }

    public static Ticker[] loadData_Mithril(Ticker[] orderedTickers){
        try (Scanner scanner = new Scanner(new File("data/MITHRIL_weekly.csv"))) {
            String line = scanner.nextLine(); 
            String[] arr = line.split(",");

            String[] models = new String[20];
            for(int m = 0; m < 20; m++){
                models[m] = arr[m+4];
            }

            line = scanner.nextLine();
            int i = 0;

            while (i < 4600 && line != null) {
                while(true){
                    if(line.length() >= 3){
                        if(line.substring(0, 3).equals("202")){
                            break;
                        }
                    }
                    line = scanner.nextLine();
                }
                
                arr = line.split(",");

                orderedTickers[i%23].price[i/23] = Double.valueOf(arr[2]);
                
                int offset = 4;
                if(!isDecision(arr[offset])){
                    offset = 5;
                }

                for(int j = 0; j < 20; j++){
                    if(arr[offset+j].contains("Buy")){
                        orderedTickers[i%23].decision[j][i/23] = 1;
                    } else if (arr[offset+j].contains("Hold")) {
                        orderedTickers[i%23].decision[j][i/23] = 0;
                    } else if (arr[offset+j].contains("Sell")) {
                        orderedTickers[i%23].decision[j][i/23] = -1;
                    } else {
                        System.out.println("error in loadmithril decision");
                        System.out.println(line);
                    }

                }

                if(scanner.hasNextLine()){
                    line = scanner.nextLine();
                    i++;
                } else {
                    line = null;
                }
            }

            scanner.close();

        Portfolio p = new Portfolio(orderedTickers);
        double[] fun = loadMktCap();
        double[] arr2 = p.computeReturns_VW(fun);
        for(int z = 0; z < 20; z++){
            System.out.println(models[z] + ": " + arr2[z]);
        }

            return orderedTickers;

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
            return null;
        }
    }

    public static double[] loadMktCap(){
        double[] ret = new double[4600];
        try (Scanner scanner = new Scanner(new File("data/MITHRIL_weekly.csv"))) {
            String line = scanner.nextLine(); 
            String[] arr = line.split(",");

            line = scanner.nextLine();
            int i = 0;

            while (i < 4600 && line != null) {
                while(true){
                    if(line.length() >= 3){
                        if(line.substring(0, 3).equals("202")){
                            break;
                        }
                    }
                    line = scanner.nextLine();
                }
                
                arr = line.split(",");
                
                int index = 24;
                if(isDecision(arr[index])){
                    index = 25;
                }

                ret[i] = Double.parseDouble(arr[index]);

                if(scanner.hasNextLine()){
                    line = scanner.nextLine();
                    i++;
                } else {
                    line = null;
                }
            }

            scanner.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
            return null;
        }

        return ret;
    }

    public static boolean isDecision(String s){
        if(s.equals("Buy")){
            return true;
        }
        if(s.equals("Hold")){
            return true;
        }
        if(s.equals("Sell")){
            return true;
        }
        return false;
    }
    
   
}