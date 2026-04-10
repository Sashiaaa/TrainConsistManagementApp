import java.util.Arrays;

public class Main {
    public static void main(String[] args) {

        String[] bogieTypes = {"Sleeper", "AC", "General", "Chair Car", "Luxury"};

        System.out.println("Original Bogie Types:");
        System.out.println(Arrays.toString(bogieTypes));

        Arrays.sort(bogieTypes);

        System.out.println("\nSorted Bogie Types (Alphabetical):");
        System.out.println(Arrays.toString(bogieTypes));

    }
}