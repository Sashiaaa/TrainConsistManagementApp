import java.util.*;

public class Main
{
    public static void main(String[] args)
    {

        int[] capacities = {72, 50, 90, 60, 65, 80};

        System.out.println("Original Capacities:");
        printArray(capacities);

        int n = capacities.length;

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                if (capacities[j] > capacities[j + 1]) {

                    int temp = capacities[j];
                    capacities[j] = capacities[j + 1];
                    capacities[j + 1] = temp;
                }
            }
        }

        System.out.println("\nSorted Capacities (Ascending):");
        printArray(capacities);

    }

    public static void printArray(int[] arr)
    {
        for (int val : arr)
        {
            System.out.print(val + " ");
        }
        System.out.println();
    }
}