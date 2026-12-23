class _5 {
    public static void main(String[] args) {
        int[] a = {10, 20, 30, 40, 50, 60};
        int k = 2;
        int[] c = new int[a.length];
        int index = 0;

        for (int i = 2; i < a.length; i++) {
            c[index++] = a[i];
        }
        for (int i = 0; i < k; i++) {
            c[index++] = a[i];
        }

        System.out.print("[");
        for (int i = 0; i < c.length; i++) {
            System.out.print(c[i]);
            if (i < c.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }
}
