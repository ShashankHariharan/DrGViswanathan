import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder out = new StringBuilder();

        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            Arrays.sort(a);
            a[0]++;

            long product = 1;

            for (int i = 0; i < n; i++) {
                product *= a[i];
            }

            out.append(product).append('\n');
        }

        System.out.print(out);
    }
}