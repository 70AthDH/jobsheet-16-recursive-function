import java.util.Scanner;

public class exp3 {
    
    static double calcProfit(double balance, int years){
        if (years == 0) {
            return  (balance);
        } else {
            return (1.11 * calcProfit(balance, years -1));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double initBal;
        int years;

        System.out.println("init balance ampount: ");
        initBal = sc.nextDouble();
        System.out.println("invest duration(years): ");
        years = sc.nextInt();

        System.out.println("bal after " + years + " years: ");
        System.out.println(calcProfit(initBal, years));
    }
}
