public class RatingDesk {
    static int parse(String text) {
        int stars = Integer.parseInt(text);
        if (stars < 1 || stars > 5) {
            throw new IllegalArgumentException("Stars: 1 to 5");
        }
        return stars;
    }

    static void rate(String text) {
        try {
            System.out.println("Saved: " + parse(text));
        } catch (IllegalArgumentException e) {
            System.out.println("Refused: " + e.getMessage());
        }
    }

    static int average(int total, int votes) {
        if (votes == 0) {
            return 0;
        }
        return total / votes;
    }

    public static void main(String[] args) {
        rate("4");
        rate("9");
        rate("five");
        System.out.println("Average: " + average(0, 0));
    }
}
