public abstract class Sweet {
    private final String name;
    private final double weight;
    private final double sugarContent;
    private final double chocolatePercentage;

    public Sweet(String name, double weight, double sugarContent, double chocolatePercentage) {
        if (weight <= 0 || sugarContent < 0 || chocolatePercentage < 0) {
            throw new IllegalArgumentException("Parameters cannot be negative");
        }
        this.name = name;
        this.weight = weight;
        this.sugarContent = sugarContent;
        this.chocolatePercentage = chocolatePercentage;
    }

    public String getName() { return name; }
    public double getWeight() { return weight; }
    public double getSugarContent() { return sugarContent; }
    public double getChocolatePercentage() { return chocolatePercentage; }
}