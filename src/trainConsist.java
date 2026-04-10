import java.util.*;

public class trainConsist
{
    public static void main(String[] args)
    {

        String[] bogieIds = {"B101", "B205", "B150", "B330", "B275"};

        Scanner scanner = new Scanner(System.in);

        System.out.println("Available Bogie IDs:");
        System.out.println(Arrays.toString(bogieIds));

        System.out.print("\nEnter Bogie ID to search: ");
        String searchKey = scanner.nextLine();

        boolean found = false;

        for (int i = 0; i < bogieIds.length; i++)
        {

            if (bogieIds[i].equals(searchKey))
            {
                System.out.println("Bogie found at index: " + i);
                found = true;
                break;
            }
        }

        if (!found)
        {
            System.out.println("Bogie ID not found in the list.");
        }
        scanner.close();
    }
}