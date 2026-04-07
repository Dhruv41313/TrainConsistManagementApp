import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class TrainConsistManagementApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Define regex patterns
        String trainIdRegex = "TRN-\\d{4}";       // TRN- followed by exactly 4 digits
        String cargoCodeRegex = "PET-[A-Z]{2}";   // PET- followed by exactly 2 uppercase letters

        // Compile patterns
        Pattern trainIdPattern = Pattern.compile(trainIdRegex);
        Pattern cargoCodePattern = Pattern.compile(cargoCodeRegex);

        // Input Train ID
        System.out.print("Enter Train ID: ");
        String trainIdInput = scanner.nextLine();

        // Validate Train ID
        Matcher trainIdMatcher = trainIdPattern.matcher(trainIdInput);
        if (trainIdMatcher.matches()) {
            System.out.println("Valid Train ID: " + trainIdInput);
        } else {
            System.out.println("Invalid Train ID format! Expected format: TRN-1234");
        }

        // Input Cargo Code
        System.out.print("Enter Cargo Code: ");
        String cargoCodeInput = scanner.nextLine();

        // Validate Cargo Code
        Matcher cargoCodeMatcher = cargoCodePattern.matcher(cargoCodeInput);
        if (cargoCodeMatcher.matches()) {
            System.out.println("Valid Cargo Code: " + cargoCodeInput);
        } else {
            System.out.println("Invalid Cargo Code format! Expected format: PET-AB");
        }

        scanner.close();
    }
}
