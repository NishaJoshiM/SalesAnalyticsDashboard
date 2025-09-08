import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        List<SalesRecord> sales = new ArrayList<>();

        // --- Step 1: Load CSV ---
        try {
            BufferedReader br = new BufferedReader(new FileReader("data/sales.csv"));
            String line = br.readLine(); // skip header
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                String date = parts[0];
                String product = parts[1];
                String customer = parts[2];
                String state = parts[3];
                int quantity = Integer.parseInt(parts[4]);
                double price = Double.parseDouble(parts[5]);

                SalesRecord record = new SalesRecord(date, product, customer, state, quantity, price);
                sales.add(record);
            }
            br.close();
        } catch (Exception e) {
            System.out.println("Error reading CSV: " + e.getMessage());
        }

        // --- Step 2: Total Revenue ---
        System.out.println("Loaded " + sales.size() + " records.");
        double totalRevenue = 0;
        for (SalesRecord r : sales) {
            totalRevenue += r.getRevenue();
        }
        System.out.println("Total Revenue = $" + totalRevenue);

        // --- Step 3: Revenue by Product ---
        Map<String, Double> productRevenue = new HashMap<>();
        Map<String, Integer> productCount = new HashMap<>();
        for (SalesRecord r : sales) {
            productRevenue.put(
                    r.getProduct(),
                    productRevenue.getOrDefault(r.getProduct(), 0.0) + r.getRevenue()
            );
            productCount.put(
                    r.getProduct(),
                    productCount.getOrDefault(r.getProduct(), 0) + 1
            );
        }

        // Sort products by revenue descending
        List<Map.Entry<String, Double>> sortedProducts = new ArrayList<>(productRevenue.entrySet());
        sortedProducts.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));

        // --- Step 4: Revenue by State ---
        Map<String, Double> stateRevenue = new HashMap<>();
        for (SalesRecord r : sales) {
            stateRevenue.put(
                    r.getState(),
                    stateRevenue.getOrDefault(r.getState(), 0.0) + r.getRevenue()
            );
        }

        // Sort states by revenue descending
        List<Map.Entry<String, Double>> sortedStates = new ArrayList<>(stateRevenue.entrySet());
        sortedStates.sort((a, b) -> Double.compare(b.getValue(), a.getValue()));

        // --- Step 5: Display Product Revenue Table ---
        System.out.println("\n📈 Product Revenue Table:");
        System.out.printf("%-10s | %-10s | %-8s\n", "Product", "Revenue", "Percentage");
        for (Map.Entry<String, Double> entry : sortedProducts) {
            double percent = entry.getValue() / totalRevenue * 100;
            System.out.printf("%-10s | $%-9.2f | %5.2f%%\n", entry.getKey(), entry.getValue(), percent);
        }

        // --- Step 6: Display State Revenue Table ---
        System.out.println("\n📊 State Revenue Table:");
        System.out.printf("%-10s | %-10s | %-8s\n", "State", "Revenue", "Percentage");
        for (Map.Entry<String, Double> entry : sortedStates) {
            double percent = entry.getValue() / totalRevenue * 100;
            System.out.printf("%-10s | $%-9.2f | %5.2f%%\n", entry.getKey(), entry.getValue(), percent);
        }

        // --- Step 7: Top N Products/States ---
        int topN = 5;
        System.out.println("\n🏅 Top " + topN + " Products:");
        for (int i = 0; i < Math.min(topN, sortedProducts.size()); i++) {
            Map.Entry<String, Double> entry = sortedProducts.get(i);
            System.out.printf("%-10s | $%.2f\n", entry.getKey(), entry.getValue());
        }

        System.out.println("\n🏅 Top " + topN + " States:");
        for (int i = 0; i < Math.min(topN, sortedStates.size()); i++) {
            Map.Entry<String, Double> entry = sortedStates.get(i);
            System.out.printf("%-10s | $%.2f\n", entry.getKey(), entry.getValue());
        }

        // --- Step 8: Average Revenue per Product ---
        System.out.println("\n📊 Average Revenue per Product:");
        for (Map.Entry<String, Double> entry : productRevenue.entrySet()) {
            int count = productCount.get(entry.getKey());
            double avg = entry.getValue() / count;
            System.out.printf("%-10s | $%.2f\n", entry.getKey(), avg);
        }

        // --- Step 9: Monthly Revenue Summary ---
        Map<String, Double> monthlyRevenue = new HashMap<>();
        for (SalesRecord r : sales) {
            String month = r.date.substring(0, 7); // YYYY-MM
            monthlyRevenue.put(month, monthlyRevenue.getOrDefault(month, 0.0) + r.getRevenue());
        }

        System.out.println("\n📆 Monthly Revenue:");
        monthlyRevenue.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .forEach(entry -> System.out.printf("%s | $%.2f\n", entry.getKey(), entry.getValue()));

        // --- Step 10: Highlight Best-Selling Product / State ---
        System.out.println("\n🏆 Best-Selling Product: " + sortedProducts.get(0).getKey() +
                " ($" + sortedProducts.get(0).getValue() + ")");
        System.out.println("🏆 Highest Revenue State: " + sortedStates.get(0).getKey() +
                " ($" + sortedStates.get(0).getValue() + ")");
    }
}


