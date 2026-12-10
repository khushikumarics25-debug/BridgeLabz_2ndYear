public class PowerFunction {
    public static int powerNaive(int x, int n) {
        if (n == 0) {
            return 1;
        }
        return x * powerNaive(x, n - 1);
    }

    public static int powerOptimized(int x, int n) {
        if (n == 0) {
            return 1;
        }
        int half = powerOptimized(x, n / 2);
        if (n % 2 == 0) {
            return half * half;
        } else {
            return x * half * half;
        }
    }

    public static void main(String[] args) {
        System.out.println(powerNaive(2, 4));
        System.out.println(powerOptimized(2, 4));
    }
}
