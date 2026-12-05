import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Zapisywanie {

    public void zapisz(String dzialanie) {

        try {
            FileWriter zapis = new FileWriter("historia.txt", true);

            String data = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));

            zapis.write(data + ";" + dzialanie + "\n");
            zapis.close();

        } catch (IOException e) {
            System.out.println("błąd zapisu");

        }
    }

    public void pokazHistorie() {

        try {
            Scanner scanner = new Scanner(new FileReader("historia.txt"));

            while(scanner.hasNextLine()) {
                System.out.println(scanner.nextLine());
            }
            scanner.close();

        } catch (IOException e) {
            System.out.println("Historia jest pusta");
        }

    }
}
