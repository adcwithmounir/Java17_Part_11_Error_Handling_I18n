import java.text.DecimalFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class EpisodeCard {
    static void card(String title, long views, double rating, LocalDateTime release) {
        var viewsFormat = new DecimalFormat("#,##0");
        var ratingFormat = new DecimalFormat("0.0");
        var releaseFormat = DateTimeFormatter.ofPattern("MMMM d, yyyy 'at' hh:mm a");
        System.out.println(title);
        System.out.println("Views: " + viewsFormat.format(views));
        System.out.println("Rating: " + ratingFormat.format(rating));
        System.out.println("Release: " + release.format(releaseFormat));
    }

    public static void main(String[] args) {
        card("Pilot", 1234567, 8.46, LocalDateTime.of(2027, 1, 7, 18, 30));
        card("The Remake", 0, 0.7, LocalDateTime.of(2027, 2, 14, 9, 5));
    }
}
