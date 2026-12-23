public class q1 {   public static void main(String[] args) {

        double a = 1, b = -5, c = 6;

        double d = b * b - 4 * a * c;

        if (a == 0) {
            System.out.println("Not a quadratic equation");
        }
        else if (d > 0) {
            double r1 = (-b + Math.sqrt(d)) / (2 * a);
            double r2 = (-b - Math.sqrt(d)) / (2 * a);

            System.out.printf("Discriminant: %.2f | Nature: Two Real Roots\n", d);
            System.out.printf("Root 1: %.2f | Root 2: %.2f", r1, r2);
        }
        else if (d == 0) {
            double r = -b / (2 * a);

            System.out.printf("Discriminant: %.2f | Nature: One Repeated Root\n", d);
            System.out.printf("Root: %.2f", r);
        }
        else {
            System.out.printf("Discriminant: %.2f | Nature: Complex (No Real Roots)", d);
        }
    }
}