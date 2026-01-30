import java.util.*;

public class TransForm{
  public static  int CalQuadratic(int a, int b, int c, int x ){
       return a*x*x + b*x + c;
  }
  public static   int[] TransForm(int []nums, int a, int b, int c){
    int n =  nums.length;
     int []ans =  new int [n];
      int left = 0;
        int right =  n-1;
        int idx = (a<=0)?0:n-1;
        while(left<=right){
          int leftValue =  CalQuadratic(a,b,c,nums[left]);
          int rightValue =  CalQuadratic(a, b, c, nums[right]);


             if(a<0){  // prabola openDownword direction
            if(leftValue<=rightValue){
               ans[idx]=leftValue;
               left++;
            } else{
              ans[idx]=rightValue;
              right--;
            }
            idx++;
             } 
             
             else{  // parabola open upword direction
               if(leftValue>=rightValue){
                ans[idx]=leftValue;
                left++;
               }  else {
                ans[idx]=rightValue;
                right--;
               }
               idx--;
             }
        }
        return ans;
  }   
  public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int[] res = TransForm(nums, a, b, c);
        for (int x : res) {
            System.out.print(x + " ");
        }
  }
}