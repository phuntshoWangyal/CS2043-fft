package datetimespike;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
public class DateTimeTest {

	public static void main(String[] args) {
		String date = "07/21/2024";
		String date2 = "09/10/2024";
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
		LocalDate d1 = LocalDate.parse(date,formatter);
		LocalDate d2 = LocalDate.parse(date2,formatter);
		String formattedD1 = d1.format(formatter);
		String formattedD2 = d2.format(formatter);
		System.out.println(formattedD1);
		System.out.println(formattedD2);
		System.out.println(d1);
		System.out.println(d2);
		
	}

}
