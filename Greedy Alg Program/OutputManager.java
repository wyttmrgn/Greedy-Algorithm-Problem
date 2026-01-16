import java.io.*;
import java.util.*;

/**
   Class that manages output for the program
   Writes results to results file
*/
public class OutputManager
{
   /**
      Writes result to the output file
      Changes the name of the original file and creates a new file with that name
      @param fileName The name of the input file
      @param results The list of the satisfied kids
      @throws IOException Throws error if has trouble reading/writing
   */
   public static void fileWriter(String fileName, List<Integer> results) throws IOException
   {
      String outputFile = fileName.substring(0, fileName.lastIndexOf(".")) + "out.txt";
      try(BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile)))
      {
      
         for(int i = 0; i < results.size(); i++)
         {
            writer.write("Children satisfied: " + results.get(i));
            writer.newLine();
         }
      }
      catch(IOException exc)
      {
         System.out.println("!ERROR!");
      }
   }
   
   /**
      Prints satisfied kids results to console
      @param results The results of satisfied kids
   */
   public static void printResults(List<Integer> results)
   {
      System.out.println();
      
      for(int i = 0; i < results.size(); i++)
      {
         System.out.println("Children satisfied: " + results.get(i));
      }
   }
}