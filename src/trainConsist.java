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

        List<Bogie> filteredBogies = bogies.stream()
                .filter(b -> b.capacity > 60)
                .collect(Collectors.toList());

        System.out.println("Filtered Bogies (Capacity > 60):");
        filteredBogies.forEach(System.out::println);
    }
}