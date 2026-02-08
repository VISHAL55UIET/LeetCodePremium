import java.util.*;

public class RangeAddition {
    public static int[] modify(int len, int[][] updates) {
        int[] diff = new int[len];
        for (int[] u : updates) {
            int l = u[0];
            int r = u[1];
            int val = u[2];
            diff[l] += val;
            if (r + 1 < len) {
                diff[r + 1] -= val;
            }
        }
        for (int i = 1; i < len; i++) {
            diff[i] += diff[i - 1];
        }
        return diff;
    }
    public static void main(String[] args) {
        int len = 5;
        int[][] updates = {
            {1, 3, 2},
            {2, 4, 3},
            {0, 2, -2}
        };
        int[] res = modify(len, updates);
        System.out.println(Arrays.toString(res));
    }
}
