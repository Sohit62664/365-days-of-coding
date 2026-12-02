import java.util.HashMap;
import java.util.HashSet;

public class Goldman_Shaks_Q1 {

    static void printer(int[][] mat) {
        HashSet<Integer> set = new HashSet<>();
        int n = mat.length;
        int m = mat[0].length;
        // row wice scanning
        for (int i = 0; i < n; i++) {
            int min = Integer.MAX_VALUE;
            int max = Integer.MIN_VALUE;

            for (int j = 0; j < m; j++) {
                min = Math.min(min, mat[i][j]);
                max = Math.max(max, mat[i][j]);
            }

            set.add(min);
            set.add(max);
            int minc = 0;
            int maxc = 0;

            for (int j = 0; j < m; j++) {
                if (mat[i][j] == min) {
                    minc++;
                }

                if (mat[i][j] == max) {
                    maxc++;
                }
            }

            if (minc > 1 || maxc > 1 || min == max) {
                System.out.println("The answer is -1");
                return;
            }

        }

        // column wise Scanning
        for (int j = 0; j < m; j++) {
            int min = Integer.MAX_VALUE;
            int max = Integer.MIN_VALUE;
            for (int i = 0; i < n; i++) {
                min = Math.min(min, mat[i][j]);
                max = Math.max(max, mat[i][j]);
            }
            set.add(min);
            set.add(max);

            int minc = 0;
            int maxc = 0;

            for (int i = 0; i < n; i++) {
                if (mat[i][j] == min) {
                    minc++;
                }

                if (mat[i][j] == max) {
                    maxc++;
                }
            }

            if (minc > 1 || maxc > 1 || min == max) {
                System.out.println("The answer is -1");
                return;
            }
        }

        System.out.println("the total such distinict elements are:- " + set.size());

    }

    public static void main(String[] args) {
        int[][] mat = {
                { 5 },
                { 2 },
                { 8 },
                { 1 },
                { 9 }
        };

        printer(mat);
    }
}
