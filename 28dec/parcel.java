class Parcel {
    public static void main(String[] args) {

        boolean fragile = true;
        boolean perishable = true;
        boolean express = true;
        int distance = 130;

        int score = 0;

        if (fragile) {
            score += 40;
        }

        if (perishable) {
            score += 50;
        }

        if (express) {
            score += 30;
        }

        if (distance > 200) {
            score += 20;
        }

        System.out.println("Priority Score: " + score);

        if (score >= 80) {
            System.out.println("Tier: Tier-1 Urgent");
        } 
        else if (score >= 40) {
            System.out.println("Tier: Tier-2 Fast");
        } 
        else {
            System.out.println("Tier: Tier-3 Standard");
        }
    }
}