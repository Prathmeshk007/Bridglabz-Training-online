import java.util.ArrayList;

public class q2 {
    public static void main(String[] args) {
        ArrayList<Integer> c = new ArrayList<>();

        for (int n = 10; n <= 30; n++) {
            boolean isPrime = true;
            for (int i = 2; i <= (int) Math.sqrt(n); i++) {
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                c.add(n);
            }
        }

        System.out.println(c);
        System.out.println(c.size());
    }
}
