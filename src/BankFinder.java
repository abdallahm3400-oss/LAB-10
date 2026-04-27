import java.io.*;
import java.net.URL;

public class BankFinder {

    public static void main(String[] args) throws IOException {


        URL url = new URL("https://ewib.nbp.pl/plewibnra?dokNazwa=plewibnra.txt");
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));


        System.out.println("Enter the first three digits of bank account");
        String accountNumber = bufferedReader.readLine();


        try (BufferedReader br = new BufferedReader(new InputStreamReader(url.openStream()))) {
            String line;
            System.out.println("Reads data from a file");

            while ((line = br.readLine()) != null) {


                    String[] words = line.split("\\s+", 2);
                    String bankNumber = words[0].trim();
                    String bankName = words[1].trim();

                    if (bankNumber.equals(accountNumber)) {
                        System.out.println("Bank number : " + bankNumber + " Your bank name is: " + bankName);
                        break;
                    }
                }
        } catch (IOException e) {
            System.out.println("Data loading error");
        }
    }
}