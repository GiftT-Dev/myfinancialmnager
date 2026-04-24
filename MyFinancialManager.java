package myfinancialmanager;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Date;

class Expense 
{
    String item;
    double cost;

    Expense(String item, double cost)
    {
        this.item = item;
        this.cost = cost;
    }
}
public class MyFinancialManager 
{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<Expense> history = new ArrayList<>();
        double totalSpent = 0;

        System.out.println("===============================");
        System.out.println("   FINANCIAL REALITY CHECK     ");
        System.out.println("===============================");
        
        while (true) {
            System.out.print("What did you buy? (or type 'stop'): ");
            String name = input.nextLine();

            if (name.equalsIgnoreCase("stop")) break;

            System.out.print("How much did it cost? R");
            
            while (!input.hasNextDouble()) {
                System.out.println("That's not a number! Try again.");
                input.next();
            }
            
            double price = input.nextDouble();
            input.nextLine(); 

            history.add(new Expense(name, price));
            totalSpent += price;
            {
               
            }

            
            System.out.println("Logged: " + name + " [R" + price + "]");
            System.out.println("Total so far: R" + totalSpent + "\n");
        }

        System.out.println("\n--- FINAL SPENDING REPORT ---");
        System.out.printf("%-15s | %-10s%n", "Item", "Cost");
        System.out.println("-------------------------------");
        for (Expense e : history) {
            System.out.printf("%-15s | R%-10.2f%n", e.item, e.cost);
        }
        System.out.println("-------------------------------");
        System.out.println("TOTAL DAMAGE: R" + totalSpent);
   
        try {
            FileWriter fileWriter = new FileWriter("DailySpending.txt", true);
            
            Date date = new Date(); 
            
            fileWriter.write("\n=====================================\n");
            fileWriter.write("ENTRY LOGGED: " + date + "\n");
            fileWriter.write("=====================================\n");
            
            fileWriter.write("ITEM\t\t\t| COST\n");
            fileWriter.write("-------------------------------------\n");
            
            for (Expense e : history) {
                fileWriter.write(e.item + "\t\t\t| R" + e.cost + "\n");
            }
            
            fileWriter.write("-------------------------------------\n");
            fileWriter.write(String.format("TOTAL DAMAGE\t\t| R%.2f\n", totalSpent));
            fileWriter.write("=====================================\n\n");
            
            fileWriter.close();
            System.out.println("\nSuccessfully saved to DailySpending.txt!");
            
        } catch (IOException e) {
            System.out.println("An error occurred while saving.");
        }

}

}


