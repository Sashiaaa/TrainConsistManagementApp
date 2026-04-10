import java.util.*;

class CargoSafetyException extends RuntimeException
{
    public CargoSafetyException(String message)
    {
        super(message);
    }
}

class GoodsBogie
{
    int id;
    String shape;
    String cargo;

    public GoodsBogie(int id, String shape)
    {
        this.id = id;
        this.shape = shape;
    }

    public void assignCargo(String cargo)
    {
        try
        {
            if (shape.equalsIgnoreCase("Rectangular") &&
                    cargo.equalsIgnoreCase("Petroleum"))
            {
                throw new CargoSafetyException(
                        "Unsafe Assignment! Petroleum cannot be loaded in Rectangular bogie ID: " + id);
            }
            this.cargo = cargo;
            System.out.println("Cargo assigned successfully to Bogie ID: " + id);

        }
        catch (CargoSafetyException e)
        {
            System.out.println("Error: " + e.getMessage());

        }
        finally
        {
            System.out.println("Cargo assignment attempted for Bogie ID: " + id);
        }
    }

    @Override
    public String toString()
    {
        return "Bogie ID: " + id + ", Shape: " + shape + ", Cargo: " + cargo;
    }
}

public class trainConsist
{
    public static void main(String[] args)
    {

        List<GoodsBogie> bogies = new ArrayList<>();

        GoodsBogie b1 = new GoodsBogie(1, "Cylindrical");
        GoodsBogie b2 = new GoodsBogie(2, "Rectangular");

        bogies.add(b1);
        bogies.add(b2);

        b1.assignCargo("Petroleum");
        System.out.println();

        b2.assignCargo("Petroleum");
        System.out.println();

        System.out.println("\nFinal Bogie Status:");
        for (GoodsBogie b : bogies)
        {
            System.out.println(b);
        }
    }
}