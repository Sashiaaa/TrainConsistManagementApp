import java.util.*;

public class trainConsist {
    public static void main(String[] args) {

        List<String> bogieIds = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter Bogie ID to search: ");
        String key = scanner.nextLine();

        try {

            if (bogieIds.isEmpty()) {
                throw new IllegalStateException("Search failed: Train has no bogies available.");
            }

            boolean found = false;

            for (String id : bogieIds) {
                if (id.equals(key)) {
                    found = true;
                    break;
                }
            }

            if (found) {
                System.out.println("Bogie found in train.");
            } else {
                System.out.println("Bogie not found.");
            }

        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("System continues execution...");

        scanner.close();
    }
}