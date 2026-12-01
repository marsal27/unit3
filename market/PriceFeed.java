
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.util.Locale;
import java.util.Scanner;


public class PriceFeed{
    private static final String API_KEY = "my key";
    private static final int POLL_MS=2000;
    private String symbol;
    private double lastPrice;
    private boolean first;
    public PriceFeed(String symbol){
        this.symbol=symbol.toUpperCase();
        first=true;
    }


    public double fetchPrice() throws Exception{
        String url = "https://finnhub.io/api/v1/quote?symbol="+ symbol+"&token="+ API_KEY;
        String data = readURL(url);
        int start = data.indexOf(":")+1;
        int end = data.indexOf(",");
        double price = Double.parseDouble(data.substring(start,end));
        if(price==0){
            throw new Exception("No price for \""+symbol+"\".Check the symbol.");

        }
        return price;
    }

    private String readURL(String address) throws Exception{
        URL url = URI.create(address).toURL();
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        int code = conn.getResponseCode();
        if(code!=200){
            throw new Exception("HTTP "+ code);
        }
        Scanner in = new Scanner(conn.getInputStream());
        String data = in.nextLine();
        in.close();
        return data;
    }
}