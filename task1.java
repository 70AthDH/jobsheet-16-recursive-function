import java.util.Scanner;

public class task1 {
    static int sumRecursive(int n, int term) {
        if (n == 1) {
            System.out.print(term);
            return term;
        } else {
            System.out.print(term + " + ");
            return term + sumRecursive(n - 1, term + 2);
        }
    }

    static int sumIterative(int n, int start) {
        int sum = 0;
        int term = start;
        for (int i = 1; i <= n; i++) {
            System.out.print(term);
            if (i < n) {
                System.out.print(" + ");
            }
            sum += term;
            term += 2;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter attendance number: ");
        int attendance = sc.nextInt();
        int start = (attendance % 2 == 1) ? 1 : 2;

        int n;
        do {
            System.out.print("Enter N: ");
            n = sc.nextInt();
        } while (n < 1);

        System.out.println("Recursive:");
        int resultRec = sumRecursive(n, start);
        System.out.println(" = " + resultRec);

        System.out.println("Iterative:");
        int resultIter = sumIterative(n, start);
        System.out.println(" = " + resultIter);
    }
}