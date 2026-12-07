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
    int numOldAttendees = 0;
    int myRead = 0;

    public OldAttendees()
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

        String attendees[][] = new String[4][numOldAttendees];

        try (Scanner myReader = new Scanner(listOfOldAttendees))
        {
            String comma = ",";
            int numCharsBeforeComma = 0; //counts the number of chars that come before each comma
            //count number of chars before each comma and test to see if it's a comma. if comma, then assign those chars before to the next index of 0-4. once line break, increase num attendees by 1 to go to next line in the array
            //j is the num 0-3 (array index) and l is the num of old attendee we are on
            int numSectionOfData = 0;
            int numCharsCoveredInLine = 1;
            int numAttendee = 1;
            int done = 1;
            myRead = 0;
            String data = myReader.nextLine();
            while(myReader.hasNextLine())
            {
                done = 0;
                System.out.print(done);
                while(done == 0)
                {
                    if(numSectionOfData <= 2)
                    {
                        if(data.substring(numCharsCoveredInLine-1, numCharsCoveredInLine).equals(","))
                        {
                            attendees[numSectionOfData][numAttendee] = data.substring(numCharsCoveredInLine-numCharsBeforeComma-1, numCharsCoveredInLine-1);
                            numCharsBeforeComma = 0;
                            numCharsCoveredInLine+=2;
                            numSectionOfData++;
                        }
                        else
                        {
                            numCharsBeforeComma++;
                            System.out.print(numCharsBeforeComma);
                            numCharsCoveredInLine++;
                        }
                    }
                    else if(numSectionOfData == 3)
                    {
                        //get the length of line 90 and record the chars after the last comma 
                        int length = data.length();
                        //fix length-2 later
                        attendees[numSectionOfData][numAttendee] = data.substring(numCharsCoveredInLine, length);
                        myReader.nextLine();
                        myRead += 1;
                        done = 1;
                    }  
                }
            }
            for(int i = 0; i < 4; i++)
            {
                for(int j = 0; j < numOldAttendees; j++)
                {
                    System.out.print(attendees[i][j]);
                }
                System.out.print("\n");
            }
        }
        catch(FileNotFoundException e)
        {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }
}


