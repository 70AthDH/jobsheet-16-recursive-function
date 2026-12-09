import java.util.Scanner;

public class exp2 {
    static int calcPower(int x, int y){
        if (y == 0) {
            return (1);
        } else {
            return (x * calcPower(x, y - 1));
        }
    }

    static void printSeries(int x, int y){
        for (int i = 0; i < y; i++){
            System.out.print(x + "x");
        }
        System.out.println("1 = " + calcPower(x, y));
    }

    static int calcPowerIterative(int x, int y){
        int result = 1;
        for (int i = 1; i <= y; i++){
            result = result * x;
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number, exponent;

        System.out.println("num to calc: ");
        number = sc.nextInt();
        System.out.println("exponent: ");
        exponent = sc.nextInt();

        System.out.println("recursive: " + calcPower(number, exponent));
        printSeries(number, exponent);
        System.out.println("iterative: " + calcPowerIterative(number, exponent));
    }
}