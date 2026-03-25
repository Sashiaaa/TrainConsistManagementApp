import java.util.HashMap;
import java.util.Map;

public class trainConsist
{

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");
        System.out.println("Bogie Capacity Mapping Module");

        HashMap<String, Integer> bogieCapacity = new HashMap<>();

        bogieCapacity.put("Engine", 0);
        bogieCapacity.put("Sleeper", 72);
        bogieCapacity.put("AC Chair", 60);
        bogieCapacity.put("First Class", 24);
        bogieCapacity.put("Cargo", 100);
        bogieCapacity.put("Guard", 2);

        System.out.println("\nTotal bogie types mapped: " + bogieCapacity.size());

        System.out.println("\n--- Bogie Capacity Details ---");
        for (Map.Entry<String, Integer> entry : bogieCapacity.entrySet())
        {
            String bogieName = entry.getKey();
            Integer capacity = entry.getValue();
            System.out.println("Bogie: " + bogieName + " | Capacity: " + capacity);
        }

        System.out.println("\n--- Lookup Example ---");
        String searchKey = "Sleeper";
        if (bogieCapacity.containsKey(searchKey))
        {
            System.out.println(searchKey + " capacity is: " + bogieCapacity.get(searchKey));
        }
        else
        {
            System.out.println(searchKey + " not found in mapping.");
        }

        System.out.println("\nProgram execution completed.");
    }
}