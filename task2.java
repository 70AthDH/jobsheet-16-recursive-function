import java.util.Scanner;

public class task2 {
    static double discountRecursive(double price, int stage, int total) {
        if (stage > total) {
            return price;
        } else {
            double newPrice = price * 0.9;
            System.out.printf("Price after discount stage %d: Rp%.2f%n", stage, newPrice);
            return discountRecursive(newPrice, stage + 1, total);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the initial price: ");
        double price = sc.nextDouble();
        System.out.print("Enter the number of discount stages: ");
        int stages = sc.nextInt();

        double finalPrice = discountRecursive(price, 1, stages);
        System.out.printf("Final price: Rp%.2f%n", finalPrice);
    }
}