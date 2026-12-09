import java.util.Scanner;
public interface exp2 {
    static int calcPower(int x, int y){
        if (y == 0) {
            return (1);
        } else {
            return (x * calcPower(x, y - 1));
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int number, exponent;

        System.out.println("num to calc: ");
        number = sc.nextInt();
        System.out.println("exponent: ");
        exponent = sc.nextInt();

        System.out.println(calcPower(number, exponent));

    }
}
