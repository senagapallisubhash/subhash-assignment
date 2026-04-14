// Program to fetch Bitcoin price in INR and convert it into words

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class Q2_BitcoinRateInWords {

    // Arrays for number to words
    static String[] ones = {"", "One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine",
            "Ten", "Eleven", "Twelve", "Thirteen", "Fourteen", "Fifteen",
            "Sixteen", "Seventeen", "Eighteen", "Nineteen"};

    static String[] tens = {"", "", "Twenty", "Thirty", "Forty", "Fifty",
            "Sixty", "Seventy", "Eighty", "Ninety"};

    // Function to convert number into words (Indian format)
    public static String convert(int num) {

        if (num == 0) return "Zero";

        if (num < 20)
            return ones[num];

        if (num < 100)
            return tens[num / 10] + " " + convert(num % 10);

        if (num < 1000)
            return ones[num / 100] + " Hundred " + convert(num % 100);

        if (num < 100000)
            return convert(num / 1000) + " Thousand " + convert(num % 1000);

        if (num < 10000000)
            return convert(num / 100000) + " Lakh " + convert(num % 100000);

        return convert(num / 10000000) + " Crore " + convert(num % 10000000);
    }

    public static void main(String[] args) {

        try {
            // API URL
            URL url = new URL("https://api.coingecko.com/api/v3/simple/price?ids=bitcoin&vs_currencies=usd,inr,eur");

            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            // Read response
            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(conn.getInputStream()));

            String response = reader.readLine();
            reader.close();

            // Example response:
            // {"bitcoin":{"usd":74855,"inr":6967345,"eur":63446}}

            // Extract INR value
            int start = response.indexOf("\"inr\":") + 6;
            int end = response.indexOf(",", start);

            int inrValue = Integer.parseInt(response.substring(start, end));

            // Print result
            System.out.println("Bitcoin Price in INR: " + inrValue);
            System.out.println("In Words: " + convert(inrValue));

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}