import java.util.Arrays;
import java.util.Comparator;

public class Gift {
    private Sweet[] items;

    public Gift(Sweet[] items) {
        if (items == null) {
            throw new NullPointerException("Items array cannot be null");
        }
        this.items = items;
    }

    public double calculateTotalWeight() {
        double total = 0;
        for (Sweet item : items) {
            if (item != null) total += item.getWeight();
        }
        return total;
    }

    public void sortBySugar() {
        Arrays.sort(items, Comparator.comparingDouble(Sweet::getSugarContent));
    }

    public Sweet findByChocolateRange(double min, double max) {
        for (Sweet item : items) {
            if (item != null && item.getChocolatePercentage() >= min
                    && item.getChocolatePercentage() <= max) {
                return item;
            }
        }
        return null;
    }

    public Sweet[] getItems() {
        return items;
    }
}