import java.util.*;

public class trainConsist {
    public static void main(String[] args) {

        String[] bogieIds = {"B101", "B150", "B205", "B275", "B330"};

        Scanner scanner = new Scanner(System.in);

        System.out.println("Sorted Bogie IDs:");
        System.out.println(Arrays.toString(bogieIds));

        System.out.print("\nEnter Bogie ID to search: ");
        String key = scanner.nextLine();

        int low = 0;
        int high = bogieIds.length - 1;
        boolean found = false;

        while (low <= high) {

            int mid = (low + high) / 2;

            int result = key.compareTo(bogieIds[mid]);

            if (result == 0) {
                System.out.println("Bogie found at index: " + mid);
                found = true;
                break;
            }
            else if (result > 0) {
                low = mid + 1;
            }
            else {
                high = mid - 1;
            }
        }

        if (!found) {
            System.out.println("Bogie ID not found.");
        }

        scanner.close();
    }
}