import java.util.*;

/**
   Class with the greedy algorithm for the program
*/
public class GreedyAlg
{
   /**
      Calculates the max number of children that can be
      satisfied with the cookie amount
      @param greed Array of greed values
      @param cookies Array of cookie values
      @return The number of satisfied children
   */
   public static int calcSatisfied(int[] greed, int[] cookies)
   {
      Arrays.sort(greed);
      Arrays.sort(cookies);
      
      int satisfied = 0;
      int cookie = 0;
      int child = 0;
      
      while(child < greed.length && cookie < cookies.length)
      {
         if(greed[child] <= cookies[cookie])
         {
            satisfied++;
            child++;
         }
         
         cookie++;
      }
   
      return satisfied;
   }
}