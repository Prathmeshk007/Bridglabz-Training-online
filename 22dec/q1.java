public class q1 {
    public static void main(String[] args) {
        int[] numbers = {153, 240, 370};

        for (int num : numbers) {
            int temp = num;
            int cubeSum = 0;

            while (temp > 0) {
                int digit = temp % 10;
                cubeSum += digit * digit * digit;
                temp /= 10;
            }

            if (cubeSum == num) {
                System.out.println(num + ": Special Match");
            } else {
                System.out.println(num + ": Regular");
            }
        }
    }
}
