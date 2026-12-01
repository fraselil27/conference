//Lily Fraser
//APCSA
//Venue.java

import java.util.Scanner;

public class Venue
{
    public int[] Details()
    {
        Scanner scan = new Scanner(System.in);
        String buffer;
        int numDetailsRequired = 4;
        int details[] = new details[4];

        System.out.println("Hello, welcome to your event planner where we will figure out all of your logistics. How many tables does your venue have?");
        details[0] = scan.nextInt();
        buffer = scan.nextLine();

        System.out.println("How many seats does each table have?");
        details[1] = scan.nextInt();
        buffer = scan.nextLine();

        System.out.println("How many people from the same company can sit at the same table?");
        details[2] = scan.nextInt();
        buffer = scan.nextLine();

        details[3] = details[0]*details[1];

        return details[];
    }
}