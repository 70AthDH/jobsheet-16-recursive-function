public class exp1 {
    static int faktorialRecursive(int n){
        if (n==0) {
            return (1);
        } else {
            return ( n * faktorialRecursive(n - 1));
        }
    }
    static int faktorialiterative(int n){
        int factor = 1;
        for (int i = n; i >= 1;i--){
            factor = factor * i;
        }
        return factor;
    }

    public static void main(String[] args) {
        System.out.println(faktorialRecursive(5));
        System.out.println(faktorialiterative(5))
        ;
    }
}
