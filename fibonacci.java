public class fibonacci {
    public static void main(String[] args) {
        int n=5;
        System.out.println(fib(n));

    }
    static int fib(int n) {
        if (n < 2) {
            return n;
        }
        return fib(n-1)+fib(n-2);
    }
}
