public class Main {
    public static void main(String[] args) {
        try {
            Sweet[] candies = {
                    new ChocolateCandy("Roshen", 50.5, 30.0, 75.0),
                    new Lollipop("Chupa Chups", 15.0, 95.0),
                    new Caramel("Korivka", 25.0, 60.0, 5.0)
            };

            Gift myGift = new Gift(candies);

            System.out.println("Total weight: " + myGift.calculateTotalWeight());

            myGift.sortBySugar();

            Sweet found = myGift.findByChocolateRange(70, 80);
            if (found != null) {
                System.out.println("Found candy: " + found.getName());
            }
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
