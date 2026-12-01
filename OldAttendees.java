//Lily Fraser
//APCSA
//OldAttendees.java

import java.io.File; //import file class
import java.io.FileNotFoundException; //import this to handle errors
import java.util.Scanner; //import scanner to read text files

public class OldAttendees
{


    File listOfOldAttendees = new File("names.csv");

    //this gets the number of 'old attendees' that are in the names.csv file

    try (Scanner myReader = new Scanner(listOfOldAttendees))
    {   
        int numOldAttendees = 0;
        while (myReader.hasNextLine())
        {
            numOldAttendees++;
        }
    }
    //need this for the program to run
    catch(FileNotFoundException e)
    {
        System.out.println("An error occurred.");
        e.printStackTrace();
    }

    String attendees[][] = [4][numOldAttendees];

    try (Scanner myReader = new Scanner(listOfOldAttendees))
    {
        while(myReader.hasNextLine())
        {
            String data = myReader.nextLine();
            for(int l = 0; l < numOldAttendees; l++)
            {
                for(int j = 0; j < 4; j++)
                {

                }
            }


        }
    }
    catch(FileNotFoundException e)
    {
        System.out.println("An error occurred.");
        e.printStackTrace();
    }
}


