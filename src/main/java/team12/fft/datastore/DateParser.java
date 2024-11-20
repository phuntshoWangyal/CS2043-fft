package main.java.team12.fft.datastore;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

//contributing author Phuntsho Wangyal Galay
public class DateParser {
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");

    // Method to parse a date string into LocalDate object
    public static LocalDate parseDate(String dateStr) {
        try {
            return LocalDate.parse(dateStr, formatter);
        } catch (Exception e) {
            System.out.println("Error parsing date: " + e.getMessage());
            return null;  // Return null or handle the error as needed
        }
    }
}

