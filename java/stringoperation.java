import java.util.Scanner;

public class StudentEmailOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input: Primary email address
        System.out.print("Enter the student's email address: ");
        String rawEmail = scanner.nextLine();

        // 9. Remove leading or trailing spaces
        String trimmedEmail = rawEmail.trim();
        System.out.println("\n9. Trimmed email address: \"" + trimmedEmail + "\"");

        // 1. Determine and display the length
        int length = trimmedEmail.length();
        System.out.println("1. Length of the email address: " + length);

        // Validate presence of '@' before extracting username and domain
        int atIndex = trimmedEmail.indexOf('@');
        if (atIndex > 0 && atIndex < trimmedEmail.length() - 1) {
            // 2. Extract and display the username
            String username = trimmedEmail.substring(0, atIndex);
            System.out.println("2. Username: " + username);

            // 3. Extract and display the domain name, then verify with "bmsce.ac.in"
            String domain = trimmedEmail.substring(atIndex + 1);
            System.out.println("3. Domain name: " + domain);
            if (domain.equalsIgnoreCase("bmsce.ac.in")) {
                System.out.println("   -> Verification: Belongs to BMSCE.");
            } else {
                System.out.println("   -> Verification: Does NOT belong to BMSCE.");
            }
        } else {
            System.out.println("2 & 3. Invalid email format (missing or misplaced '@').");
        }

        // 4. Convert to lowercase
        String lowerEmail = trimmedEmail.toLowerCase();
        System.out.println("4. Lowercase email address: " + lowerEmail);

        // 5. Check whether the email starts with a given prefix
        System.out.print("\nEnter a prefix to check (e.g., registration number): ");
        String prefix = scanner.nextLine().trim();
        if (lowerEmail.startsWith(prefix.toLowerCase())) {
            System.out.println("5. Yes, the email starts with \"" + prefix + "\".");
        } else {
            System.out.println("5. No, the email does NOT start with \"" + prefix + "\".");
        }

        // 6. Check whether the email ends with "bmsce.ac.in"
        boolean endsWithValidDomain = lowerEmail.endsWith("bmsce.ac.in");
        System.out.println("6. Ends with \"bmsce.ac.in\": " + endsWithValidDomain);

        // 7. Replace "bmsce.ac.in" with "cse.bmsce.ac.in"
        String updatedEmail = lowerEmail.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("7. Updated email address: " + updatedEmail);

        // 8. Check whether the email contains a specific sequence
        System.out.print("\nEnter a character or sequence to search (e.g., \"cse\" or \"2025\"): ");
        String sequence = scanner.nextLine().trim();
        boolean containsSeq = lowerEmail.contains(sequence.toLowerCase());
        System.out.println("8. Contains \"" + sequence + "\": " + containsSeq);

        // 10. Compare two email addresses ignoring case
        System.out.print("\nEnter a second email address to compare: ");
        String secondEmail = scanner.nextLine().trim();
        if (trimmedEmail.equalsIgnoreCase(secondEmail)) {
            System.out.println("10. Both email addresses are identical (ignoring case).");
        } else {
            System.out.println("10. The two email addresses are different.");
        }

        scanner.close();
    }
}
