public class Main {
    public static void main(String[] args) {
        double springCost = 120.50;
        double summerCost = 200.75;
        double fallCost = 150.25;
        double winterCost = 300.00;

        double totalYearly = springCost + summerCost + fallCost + winterCost;

        System.out.println("Spring cost: $" + springCost);
        System.out.println("Summer cost: $" + summerCost);
        System.out.println("Fall cost: $" + fallCost);
        System.out.println("Winter cost: $" + winterCost);
        System.out.printf("Total yearly maintenance cost: $%.2f%n", totalYearly);
    }
}
