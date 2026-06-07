import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class Task4CurrencyConverter {

    public static double fetchExchangeRate(String baseCurrency, String targetCurrency) {
        try {
            String apiUrl = "https://api.exchangerate-api.com/v4/latest/" + baseCurrency;
            HttpURLConnection connection = (HttpURLConnection) new URL(apiUrl).openConnection();
            connection.setRequestMethod("GET");

            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            JSONObject json = new JSONObject(response.toString());
            JSONObject rates = json.getJSONObject("rates");

            if (!rates.has(targetCurrency)) {
                System.out.println("Target currency not found: " + targetCurrency);
                return -1;
            }

            return rates.getDouble(targetCurrency);

        } catch (Exception e) {
            System.out.println("Error fetching exchange rate: " + e.getMessage());
            return -1;
        }
    }

    public static void currencyconverter() {
        Scanner sc = new Scanner(System.in);

        System.out.println("\nCURRENCY CONVERTER");
        System.out.println("Common currencies: USD, EUR, GBP, INR, JPY, AUD, CAD, AED");

        System.out.print("Enter base currency : ");
        String base = sc.next().toUpperCase();

        System.out.print("Enter target currency : ");
        String target = sc.next().toUpperCase();

        System.out.print("Enter amount in " + base + ": ");
        double amount = sc.nextDouble();

        if (amount <= 0) {
            System.out.println("Invalid amount! Must be greater than 0.");
            return;
        }

        double rate = fetchExchangeRate(base, target);

        if (rate != -1) {
            double converted = amount * rate;
            System.out.printf("%.2f %s = %.2f %s%n", amount, base, converted, target);
            System.out.printf("Exchange Rate: 1 %s = %.4f %s%n", base, rate, target);
        }

        sc.close();
    }
}