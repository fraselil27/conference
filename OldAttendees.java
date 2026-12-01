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
        String comma = ",";
        int counter = 0; //counts the number of chars that come before each comma
        //count number of chars before each comma and test to see if it's a comma. if comma, then assign those chars before to the next index of 0-4. once line break, increase num attendees by 1 to go to next line in the array
        //j is the num 0-3 (array index) and l is the num of old attendee we are on
        while(myReader.hasNextLine())
        {
            String data = myReader.nextLine();
            if(j <= 2)
            {
                if(str.substring(i-1, i).equals(","))
                {
                    attendees[j][l] = data.substring(i-counter, i-1);
                    counter = 0;
                    i+=2;
                    j++;
                }
                //need to test to see if there is a line break if j = 4
                else
                {
                    counter++;
                    i++;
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


