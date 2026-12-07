import java.io.File; //import file class
import java.io.FileNotFoundException; //import this to handle errors
import java.util.Scanner; //import scanner to read text files

public class NumLines
{
    File listOfOldAttendees = new File("names.csv");

    //this gets the number of 'old attendees' that are in the names.csv file
    int numOldAttendees = 0;
    int myRead = 0;
    public NumLines()
    {
        try (Scanner myReader = new Scanner(listOfOldAttendees))
        {   
        
            while (myReader.hasNextLine())
            {
               numOldAttendees++;
               myReader.nextLine();
               myRead += 1;
               System.out.println(numOldAttendees);
            }
        }
        //need this for the program to run
        catch(FileNotFoundException e)
        {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
        System.out.println(numOldAttendees);
    }
}