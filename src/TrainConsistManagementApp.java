import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class TrainConsistManagementApp {

    // Pre-compile regex patterns (better practice for reuse)
    private static final Pattern TRAIN_ID_PATTERN = Pattern.compile("TRN-\\d{4}");
    private static final Pattern CARGO_CODE_PATTERN = Pattern.compile("PET-[A-Z]{2}");

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        Scanner scanner = new Scanner(System.in);

        // User input
        System.out.print("Enter Train ID (format TRN-1234): ");
        String trainId = scanner.nextLine();

        System.out.print("Enter Cargo Code (format PET-AB): ");
        String cargoCode = scanner.nextLine();

        // Validation using Matcher
        boolean isTrainValid = validateInput(TRAIN_ID_PATTERN, trainId);
        boolean isCargoValid = validateInput(CARGO_CODE_PATTERN, cargoCode);

        // Output results
        if (isTrainValid) {
            System.out.println("Train ID is valid.");
        } else {
            System.out.println("Invalid Train ID! Expected format: TRN-1234");
        }

        if (isCargoValid) {
            System.out.println("Cargo Code is valid.");
        } else {
            System.out.println("Invalid Cargo Code! Expected format: PET-AB");
        }

        // Program continues...
        scanner.close();
    }

    // Reusable validation method
    private static boolean validateInput(Pattern pattern, String input) {
        Matcher matcher = pattern.matcher(input);
        return matcher.matches();
    }
}