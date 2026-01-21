import java.util.Scanner;
import java.net.HttpURLConnection;
import java.net.URL;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * CODSOFT Java Internship - Task 4
 * CURRENCY CONVERTER
 * 
 * Features:
 * - Select base and target currency
 * - Fetch real-time exchange rates from API
 * - Convert amounts between currencies
 * - Display conversion results with symbols
 * - Support for multiple conversions
 * 
 * @author Vikas
 */
public class CurrencyConverter {
    
    // Free API for exchange rates (no API key required for basic usage)
    private static final String API_BASE_URL = "https://api.exchangerate-api.com/v4/latest/";
    
    private Scanner scanner;
    
    // Supported currencies with their symbols and names
    private static final String[][] CURRENCIES = {
        {"USD", "$", "US Dollar"},
        {"EUR", "€", "Euro"},
        {"GBP", "£", "British Pound"},
        {"INR", "₹", "Indian Rupee"},
        {"JPY", "¥", "Japanese Yen"},
        {"AUD", "A$", "Australian Dollar"},
        {"CAD", "C$", "Canadian Dollar"},
        {"CHF", "CHF", "Swiss Franc"},
        {"CNY", "¥", "Chinese Yuan"},
        {"SGD", "S$", "Singapore Dollar"},
        {"AED", "د.إ", "UAE Dirham"},
        {"SAR", "﷼", "Saudi Riyal"}
    };
    
    public CurrencyConverter() {
        scanner = new Scanner(System.in);
    }
    
    /**
     * Main method to run the converter
     */
    public void run() {
        printWelcomeBanner();
        
        boolean continueConverting = true;
        
        while (continueConverting) {
            try {
                performConversion();
            } catch (Exception e) {
                System.out.println("\n❌ Error: " + e.getMessage());
                System.out.println("💡 Please check your internet connection and try again.");
            }
            
            System.out.print("\n🔄 Do you want to perform another conversion? (yes/no): ");
            String response = scanner.next().toLowerCase();
            continueConverting = response.equals("yes") || response.equals("y");
        }
        
        System.out.println("\n👋 Thank you for using Currency Converter!");
        scanner.close();
    }
    
    /**
     * Perform a single currency conversion
     */
    private void performConversion() throws Exception {
        displayCurrencyList();
        
        // Get base currency
        System.out.print("\n💱 Enter BASE currency code (e.g., USD): ");
        String baseCurrency = scanner.next().toUpperCase();
        
        if (!isValidCurrency(baseCurrency)) {
            System.out.println("⚠️ Currency not in our list, but will try to fetch...");
        }
        
        // Get target currency
        System.out.print("🎯 Enter TARGET currency code (e.g., INR): ");
        String targetCurrency = scanner.next().toUpperCase();
        
        if (!isValidCurrency(targetCurrency)) {
            System.out.println("⚠️ Currency not in our list, but will try to fetch...");
        }
        
        // Get amount
        System.out.print("💰 Enter amount to convert: ");
        while (!scanner.hasNextDouble()) {
            System.out.print("❌ Invalid input! Please enter a number: ");
            scanner.next();
        }
        double amount = scanner.nextDouble();
        
        if (amount <= 0) {
            System.out.println("❌ Amount must be greater than 0!");
            return;
        }
        
        // Fetch exchange rate and convert
        System.out.println("\n⏳ Fetching latest exchange rates...");
        double exchangeRate = fetchExchangeRate(baseCurrency, targetCurrency);
        double convertedAmount = amount * exchangeRate;
        
        // Display result
        displayConversionResult(baseCurrency, targetCurrency, amount, convertedAmount, exchangeRate);
    }
    
    /**
     * Fetch exchange rate from API
     */
    private double fetchExchangeRate(String baseCurrency, String targetCurrency) throws Exception {
        String urlString = API_BASE_URL + baseCurrency;
        URL url = new URL(urlString);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setConnectTimeout(5000);
        connection.setReadTimeout(5000);
        
        int responseCode = connection.getResponseCode();
        
        if (responseCode != 200) {
            throw new Exception("Failed to fetch exchange rates. HTTP Error: " + responseCode);
        }
        
        BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
        StringBuilder response = new StringBuilder();
        String line;
        
        while ((line = reader.readLine()) != null) {
            response.append(line);
        }
        reader.close();
        
        // Parse JSON manually (simple parsing for this use case)
        String jsonResponse = response.toString();
        double rate = parseRateFromJson(jsonResponse, targetCurrency);
        
        return rate;
    }
    
    /**
     * Simple JSON parser to extract exchange rate
     */
    private double parseRateFromJson(String json, String targetCurrency) throws Exception {
        // Find the rates section
        int ratesIndex = json.indexOf("\"rates\"");
        if (ratesIndex == -1) {
            throw new Exception("Invalid API response format");
        }
        
        // Find the target currency rate
        String searchKey = "\"" + targetCurrency + "\":";
        int currencyIndex = json.indexOf(searchKey);
        
        if (currencyIndex == -1) {
            throw new Exception("Currency '" + targetCurrency + "' not found in API response");
        }
        
        // Extract the rate value
        int startIndex = currencyIndex + searchKey.length();
        int endIndex = startIndex;
        
        while (endIndex < json.length() && 
               (Character.isDigit(json.charAt(endIndex)) || json.charAt(endIndex) == '.')) {
            endIndex++;
        }
        
        String rateString = json.substring(startIndex, endIndex);
        return Double.parseDouble(rateString);
    }
    
    /**
     * Display the conversion result
     */
    private void displayConversionResult(String base, String target, double amount, 
                                         double converted, double rate) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("           💱 CONVERSION RESULT 💱");
        System.out.println("=".repeat(50));
        
        String baseSymbol = getCurrencySymbol(base);
        String targetSymbol = getCurrencySymbol(target);
        String baseName = getCurrencyName(base);
        String targetName = getCurrencyName(target);
        
        System.out.println("\n📊 Exchange Rate:");
        System.out.printf("   1 %s = %.4f %s%n", base, rate, target);
        
        System.out.println("\n💰 Conversion:");
        System.out.printf("   %s %.2f (%s)%n", baseSymbol, amount, baseName);
        System.out.println("   ⬇️");
        System.out.printf("   %s %.2f (%s)%n", targetSymbol, converted, targetName);
        
        System.out.println("\n📅 Rate fetched in real-time from exchange API");
        System.out.println("=".repeat(50));
    }
    
    /**
     * Display list of supported currencies
     */
    private void displayCurrencyList() {
        System.out.println("\n" + "-".repeat(50));
        System.out.println("📋 POPULAR CURRENCIES:");
        System.out.println("-".repeat(50));
        System.out.printf("%-6s %-6s %-20s%n", "Code", "Symbol", "Name");
        System.out.println("-".repeat(50));
        
        for (String[] currency : CURRENCIES) {
            System.out.printf("%-6s %-6s %-20s%n", currency[0], currency[1], currency[2]);
        }
        
        System.out.println("-".repeat(50));
        System.out.println("💡 You can also enter other valid currency codes!");
    }
    
    /**
     * Check if currency is in our predefined list
     */
    private boolean isValidCurrency(String code) {
        for (String[] currency : CURRENCIES) {
            if (currency[0].equals(code)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Get currency symbol
     */
    private String getCurrencySymbol(String code) {
        for (String[] currency : CURRENCIES) {
            if (currency[0].equals(code)) {
                return currency[1];
            }
        }
        return code;
    }
    
    /**
     * Get currency name
     */
    private String getCurrencyName(String code) {
        for (String[] currency : CURRENCIES) {
            if (currency[0].equals(code)) {
                return currency[2];
            }
        }
        return code;
    }
    
    /**
     * Print welcome banner
     */
    private void printWelcomeBanner() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("       💱 REAL-TIME CURRENCY CONVERTER 💱");
        System.out.println("            CODSOFT Java Internship");
        System.out.println("                    Task 4");
        System.out.println("=".repeat(50));
        System.out.println("\n📋 This converter will:");
        System.out.println("   • Let you choose base and target currencies");
        System.out.println("   • Fetch LIVE exchange rates from the internet");
        System.out.println("   • Convert any amount between currencies");
        System.out.println("   • Display results with currency symbols");
        System.out.println("\n⚠️  Note: Requires active internet connection!");
    }
    
    /**
     * Main method - Entry point
     */
    public static void main(String[] args) {
        CurrencyConverter converter = new CurrencyConverter();
        converter.run();
    }
}
