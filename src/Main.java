import java.time.OffsetDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.Locale;

public class Main {
    public static void main(String[] args) {

        OffsetDateTime dataNuova = Data.date().plusYears(1).minusMonths(1).plusDays(7);

        DateTimeFormatter formatter = DateTimeFormatter
                .ofLocalizedDate(FormatStyle.FULL)
                .withLocale(Locale.ITALY);

        String originaleFormattata = Data.date().format(formatter);
        String nuovaFormattata = dataNuova.format(formatter);


        System.out.println("Data Originale: " + originaleFormattata);
        System.out.println("Data Nuova: " + nuovaFormattata);
    }
}
