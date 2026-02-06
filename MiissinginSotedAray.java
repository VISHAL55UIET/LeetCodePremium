import java.util.*;
public class MiissinginSotedAray {
      public static int missing(int []nums, int i){
        return nums[i]-nums[0]-i;
      }
      public static int missingElement(int []nums, int k){
          int n =  nums.length;
          int totalMissing =  missing(nums,n-1);
          if(k>totalMissing){
           return nums[n-1]+(k-totalMissing);
          }
          int left = 0;
          int right =  n-1;
          while(left<right){
            int mid =  left+(right-left)/2;
            if(missing(nums, mid)<k){
               left = mid+1;
            } else {
              right =  mid;
            }
          }
          return nums[left-1]+ (k-missing(nums, left-1));
      } 
      public static void main(String[] args) {
        int []nums = {4,7,9,10};
        int k = 6;
        System.out.println(missingElement(nums,k));
      }
}
