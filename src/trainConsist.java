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

    public int getCapacity()
    {
        return capacity;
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

        int totalCapacity = bogies.stream()
                .map(b -> b.getCapacity())
                .reduce(0, Integer::sum);

        System.out.println("Total Seating Capacity: " + totalCapacity);

    }
}