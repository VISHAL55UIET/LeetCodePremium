import java.util.*;
public class MaxProfitSubarra {
      public static int maxProfit(int w, int[]cost, int []profit){
         int left = 0;
         int currentProfit =0;
         int currentCost = 0;
         int maxProfit = 0;
         for(int right = 0;right<cost.length;right++){
          currentCost+=cost[right]; 
          currentProfit+=profit[right];

          // shrink the windo;
           while(currentCost>w){
               currentCost-=cost[left];
               currentProfit-=profit[left];
               left++;
           }
           maxProfit = Math.max(maxProfit,currentProfit);
         }
         return maxProfit;

      }
      public static void main(String[] args) {
         int  w = 10;
       int []cost = {2,3,5,4};
       int []profit = {6,7,8,9};
       System.out.println(maxProfit(w, cost, profit));
      }
}
