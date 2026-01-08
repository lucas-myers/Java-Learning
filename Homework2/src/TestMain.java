import java.util.Scanner;

public class TestMain {
    public static void main(String[] args){

        CompareEfficiency obj1 = new CompareEfficiency();

        Scanner input = new Scanner(System.in);

        System.out.println("Enter the lumens for lightbulb 1:");
        int lumens1 = input.nextInt();

        System.out.println("Enter the wattage for lightbulb 1:");
        int wattage1 = input.nextInt();

        System.out.println("Enter the lumens for lightbulb 2:");
        int lumens2 = input.nextInt();

        System.out.println("Enter the wattage for lightbulb 2:");
        int wattage2 = input.nextInt();

        input.close();

        obj1.calculateEfficiency(lumens1, wattage1, lumens2, wattage2);



    }
}
