import java.io.*;
import java.util.*;

/**
   The main class for the GreedCookieProgram
*/
public class GreedCookieProgram
{
   /**
      The main program for the GreedCookieProgram
      Takes in input file, calculates satisfied children, and outputs/writes results to console/new file
      @param args Not used in this program
      @throws IOException Throws exception if reading/writing has an error
   */
   public static void main(String[] args) throws IOException
   {      
      String inputFile = InputManager.getInputFile();
      
      List<int[]> greedList = InputManager.getGreed(inputFile);
      List<int[]> cookieList = InputManager.getCookies(inputFile);
      
      List<Integer> satisfiedChildren = new ArrayList<>();
      
      for(int i = 0; i < greedList.size(); i++)
      {
         int satisfied = GreedyAlg.calcSatisfied(greedList.get(i), cookieList.get(i));
         satisfiedChildren.add(satisfied);         
      }
      
      OutputManager.fileWriter(inputFile, satisfiedChildren);
      OutputManager.printResults(satisfiedChildren);
         
   }
}