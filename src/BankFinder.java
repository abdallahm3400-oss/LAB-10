import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.Scanner;

public class BankFinder {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the first 3 digits of your bank account number: ");
        String inputDigits = scanner.nextLine().trim();

        String fileUrl = "https://ewib.nbp.pl/plewibnra?dokNazwa=plewibnra.txt";



        String foundBankName = null;
        String foundBankCode = null;

        try (

                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(new URL(fileUrl).openStream(), "UTF-8")
                )
        ) {
            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) continue;

                String trimmed = line.trim();

                if (trimmed.startsWith(inputDigits)) {

                    String[] parts = trimmed.split("\\s{2,}", 2);

                    if (parts.length >= 2) {
                        foundBankCode = parts[0].trim();
                        foundBankName = parts[1].trim();
                    } else {
                        foundBankCode = inputDigits;
                        foundBankName = trimmed.substring(inputDigits.length()).trim();
                    }

                    break;
                }
            }

        } catch (Exception e) {

            System.out.println("Error loading bank data: " + e.getMessage());
            return;
        }


        System.out.println("   RESULT   ");
        if (foundBankName != null) {
            System.out.println("Bank code prefix : " + foundBankCode);
            System.out.println("Bank name        : " + foundBankName);
            System.out.println("\nYour account starting with '" + inputDigits +
                    "' belongs to: " + foundBankName);
        } else {

            System.out.println("No bank found for the code: " + inputDigits);
            System.out.println("Please double-check the first 3 digits of your account number.");
        }

        scanner.close();
    }
}




