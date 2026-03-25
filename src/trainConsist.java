import java.util.ArrayList;
import java.util.List;
public class trainConsist
{
    public static void main(String[] args)
    {
        System.out.println("=== Train Consist Management App ===");

        List<String> trainConsist = new ArrayList<>();

        trainConsist.add("Sleeper");
        trainConsist.add("AC Chair");
        trainConsist.add("First Class");

        System.out.println("Bogies after addition: " + trainConsist);

        trainConsist.remove("AC Chair");

        System.out.println("Is Sleeper present? " + trainConsist.contains("Sleeper"));

        System.out.println("Final train consist: " + trainConsist);
    }
}