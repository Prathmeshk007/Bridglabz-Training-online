class audit {
    public static void main(String[] args) {

        int[] deposits = {500, 0, 1200, 99999, 300};
        int total = 0;

        for (int i = 0; i < deposits.length; i++) {

            if (deposits[i] == 0) {
                continue;
            }

            if (deposits[i] == 99999) {
                break;
            }

            total = total + deposits[i];
        }

        System.out.println("Audited Valid Total: Rs " + total);
    }
}