import java.util.*;
import java.util.stream.*;

class Bogie
{
    int id;
    String type;
    int capacity;

    public Bogie(int id, String type, int capacity)
    {
        this.id = id;
        this.type = type;
        this.capacity = capacity;
    }

    public String getType()
    {
        return type;
    }

    @Override
    public String toString()
    {
        return "Bogie ID: " + id + ", Type: " + type + ", Capacity: " + capacity;
    }
}

public class trainConsist
{
    public static void main(String[] args)
    {

        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie(1, "Sleeper", 72));
        bogies.add(new Bogie(2, "AC", 50));
        bogies.add(new Bogie(3, "General", 90));
        bogies.add(new Bogie(4, "Chair Car", 60));
        bogies.add(new Bogie(5, "AC", 65));
        bogies.add(new Bogie(6, "Sleeper", 80));

        Map<String, List<Bogie>> groupedBogies = bogies.stream()
                .collect(Collectors.groupingBy(b -> b.getType()));

        System.out.println("Grouped Bogies by Type:\n");

        for (Map.Entry<String, List<Bogie>> entry : groupedBogies.entrySet()) {
            System.out.println("Type: " + entry.getKey());

            for (Bogie b : entry.getValue()) {
                System.out.println("   " + b);
            }
            System.out.println();
        }
    }
}