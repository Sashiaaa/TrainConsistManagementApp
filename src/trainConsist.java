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
}

public class trainConsist
{
    public static void main(String[] args)
    {

        List<Bogie> bogies = new ArrayList<>();
        for (int i = 1; i <= 100000; i++)
        {
            bogies.add(new Bogie(i, "Type" + (i % 3), (i % 100) + 1));
        }

        long startLoop = System.nanoTime();

        List<Bogie> loopResult = new ArrayList<>();
        for (Bogie b : bogies)
        {
            if (b.getCapacity() > 60)
            {
                loopResult.add(b);
            }
        }

        long endLoop = System.nanoTime();
        long loopTime = endLoop - startLoop;

        long startStream = System.nanoTime();

        List<Bogie> streamResult = bogies.stream()
                .filter(b -> b.getCapacity() > 60)
                .collect(Collectors.toList());

        long endStream = System.nanoTime();
        long streamTime = endStream - startStream;

        System.out.println("Loop Filtering Time   : " + loopTime + " ns");
        System.out.println("Stream Filtering Time : " + streamTime + " ns");

        if (loopTime < streamTime)
        {
            System.out.println("Loop is faster ⚡");
        }
        else
        {
            System.out.println("Stream is faster 🚀");
        }
    }
}