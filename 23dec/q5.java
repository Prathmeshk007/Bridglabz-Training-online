class q5 {
    public static void main(String[] args) {

        int permission = 5;

        if ((permission & 1) != 0) {
            System.out.println("View: Yes");
        } else {
            System.out.println("View: No");
        }

        if ((permission & 2) != 0) {
            System.out.println("Edit: Yes");
        } else {
            System.out.println("Edit: No");
        }

        if ((permission & 4) != 0) {
            System.out.println("Delete: Yes");
        } else {
            System.out.println("Delete: No");
        }
    }
}

