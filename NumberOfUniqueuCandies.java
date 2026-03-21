import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class NumberOfUniqueuCandies {
    public static int maxUniqueCandies(int[] candies, int k) {

        int n = candies.length;

        Map<Integer, Integer> totalFreq = new HashMap<>();
        for (int c : candies) {
            totalFreq.put(c, totalFreq.getOrDefault(c, 0) + 1);
        }

        int totalUnique = totalFreq.size();

        Map<Integer, Integer> windowFreq = new HashMap<>();
        int removedUnique = 0;
        int maxKeep = 0;

        int left = 0;

        for (int right = 0; right < n; right++) {

            int candy = candies[right];
            windowFreq.put(candy, windowFreq.getOrDefault(candy, 0) + 1);

            if (windowFreq.get(candy).equals(totalFreq.get(candy))) {
                removedUnique++;
            }

            if (right - left + 1 > k) {

                int leftCandy = candies[left];

                if (windowFreq.get(leftCandy).equals(totalFreq.get(leftCandy))) {
                    removedUnique--;
                }

                windowFreq.put(leftCandy, windowFreq.get(leftCandy) - 1);
                if (windowFreq.get(leftCandy) == 0) {
                    windowFreq.remove(leftCandy);
                }

                left++;
            }

            if (right - left + 1 == k) {
                maxKeep = Math.max(maxKeep, totalUnique - removedUnique);
            }
        }

        return maxKeep;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();   // size
        int k = sc.nextInt();   // window size

        int[] candies = new int[n];
        for (int i = 0; i < n; i++) {
            candies[i] = sc.nextInt();
        }

        int result = maxUniqueCandies(candies, k);
        System.out.println(result);
    }
}
