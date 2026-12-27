import java.text.MessageFormat;
import java.util.Locale;
import java.util.ResourceBundle;

public class SeriesMenu {
    static void menu(Locale locale, String viewer, int episodes) {
        var bundle = ResourceBundle.getBundle("Menu", locale);
        System.out.println(bundle.getString("app"));
        System.out.println(MessageFormat.format(bundle.getString("welcome"), viewer, episodes));
        System.out.println("1. " + bundle.getString("play"));
        System.out.println("2. " + bundle.getString("quit"));
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        menu(new Locale("es"), "Lucia", 2);
        menu(Locale.FRANCE, "Hugo", 5);
    }
}
