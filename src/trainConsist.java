import java.util.*;
import java.util.stream.*;

class Bogie
{
    int id;
    String type;   // e.g., Cylindrical, Box
    String cargo;  // e.g., Petroleum, Coal, Goods

    public Bogie(int id, String type, String cargo)
    {
        this.id = id;
        this.type = type;
        this.cargo = cargo;
    }

    public String getType()
    {
        return type;
    }

    public String getCargo()
    {
        return cargo;
    }

    @Override
    public String toString()
    {
        return "Bogie ID: " + id + ", Type: " + type + ", Cargo: " + cargo;
    }
}

public class trainConsist
{
    public static void main(String[] args)
    {

        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie(1, "Cylindrical", "Petroleum"));
        bogies.add(new Bogie(2, "Box", "Coal"));
        bogies.add(new Bogie(3, "Cylindrical", "Petroleum"));
        bogies.add(new Bogie(4, "Box", "Goods"));

        boolean isSafe = bogies.stream()
                .allMatch(b ->
                        // Rule: If Cylindrical → only Petroleum allowed
                        !(b.getType().equalsIgnoreCase("Cylindrical")
                                && !b.getCargo().equalsIgnoreCase("Petroleum"))
                );

        if (isSafe)
        {
            System.out.println("Train is SAFETY COMPLIANT ✅");
        }
        else
        {
            System.out.println("Train is NOT SAFE ❌");
        }
    }
}