import java.util.ArrayList;

class sort {
    public static void main(String[] args) {

        int[] a = {10, 20, 20, 30, 50};
        int[] b = {20, 30, 30, 40, 50};

        ArrayList<Integer> result = new ArrayList<>();

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b.length; j++) {

                if (a[i] == b[j] && !result.contains(a[i])) {
                    result.add(a[i]);
                }

            }
        }

        System.out.println("Unique Shared Codes: " + result);
    }
}
