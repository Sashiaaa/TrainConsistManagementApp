import java.util.*;

class InvalidCapacityException extends Exception
{
    public InvalidCapacityException(String message)
    {
        super(message);
    }
}

class PassengerBogie
{
    int id;
    String type;
    int capacity;

    public PassengerBogie(int id, String type, int capacity) throws InvalidCapacityException
    {
        if (capacity <= 0)
        {
            throw new InvalidCapacityException("Capacity must be greater than 0. Given: " + capacity);
        }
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

        List<PassengerBogie> bogies = new ArrayList<>();

        try
        {
            PassengerBogie b1 = new PassengerBogie(1, "Sleeper", 72);
            bogies.add(b1);

            PassengerBogie b2 = new PassengerBogie(2, "AC", -10);
            bogies.add(b2);

        }
        catch (InvalidCapacityException e)
        {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\nValid Bogies in Train:");
        for (PassengerBogie b : bogies)
        {
            System.out.println(b);
        }

    }
}