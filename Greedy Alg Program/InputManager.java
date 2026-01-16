import java.io.*;
import java.util.*;

/**
   Class that manages the input for the program
   Gets cookie and greed data from input file
*/
public class InputManager
{
   
   /**
      Reads input file and extracts greed from it
      @param fileName Name of input file
      @return A list of greed values
   */
   public static List<int[]> getGreed(String fileName)
   {
      List<int[]> greedValues = new ArrayList<>();
      File file = new File(fileName);
      
      try(Scanner reader = new Scanner(file))
      {
         int numOfSets = Integer.parseInt(reader.nextLine());
                     
         for(int i = 0; i < numOfSets; i++)
         {
            String[] greedParts = reader.nextLine().trim().split(" ");
            int[] greed = new int[greedParts.length];

            for(int j = 0; j < greedParts.length; j++)
            {
               greed[j] = Integer.parseInt(greedParts[j]);
            }  
               
            greedValues.add(greed);
            reader.nextLine();
         }
      }
      catch(Exception exc)
      {
         System.out.println("!ERROR! getGreed is experencing an error.");
      }
      
      return greedValues;
   }
   
   /**
      Reads input file and extracts cookies from it
      @param fileName Name of input file
      @return A list of cookie values
   */
   public static List<int[]> getCookies(String fileName)
   {
      List<int[]> cookieValues = new ArrayList<>();
      File file = new File(fileName);
      
      try(Scanner reader = new Scanner(file))
      {         
         int numOfSets = Integer.parseInt(reader.nextLine());         
         
         reader.nextLine(); 
           
         for(int i = 0; i < numOfSets; i++)
         {
            String[] cookieParts = reader.nextLine().trim().split(" ");
            int[] cookies = new int[cookieParts.length];
            
            for(int j = 0; j < cookieParts.length; j++)
            {
               cookies[j] = Integer.parseInt(cookieParts[j]);
            }  
               
            cookieValues.add(cookies);
            if(reader.hasNextLine())
               reader.nextLine();
         }
      }
      catch(Exception exc)
      {
         System.out.println("!ERROR! getCookies is experiencing an error.");
      }
      
      return cookieValues;
   }
   
   /**
     Gets user input file name
     @return The name of the input file 
   */
   public static String getInputFile()
   {
      Scanner input = new Scanner(System.in);
      System.out.print("What is your file name?: ");
      String fileName = input.next();
      
      return fileName;

   }

}