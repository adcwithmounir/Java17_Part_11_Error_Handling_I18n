import java.text.NumberFormat;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;

public class MovieCard {
    static void card(Locale locale, long views, double price, LocalDate release) {
        var viewsFormat = NumberFormat.getCompactNumberInstance(locale, NumberFormat.Style.LONG);
        var priceFormat = NumberFormat.getCurrencyInstance(locale);
        var dateFormat = DateTimeFormatter.ofLocalizedDate(FormatStyle.LONG).withLocale(locale);
        System.out.println(locale.getDisplayCountry());
        System.out.println("Views: " + viewsFormat.format(views));
        System.out.println("Price: " + priceFormat.format(price));
        System.out.println("Release: " + release.format(dateFormat));
    }

    public static void main(String[] args) throws ParseException {
        var release = LocalDate.of(2027, 1, 8);
        card(Locale.US, 12_345_678, 9.99, release);
        card(new Locale("pt", "BR"), 12_345_678, 9.99, release);
        var french = NumberFormat.getInstance(Locale.FRANCE);
        System.out.println("Typed price: " + french.parse("9.99"));
    }
}
