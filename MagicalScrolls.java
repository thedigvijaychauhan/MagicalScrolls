
public class MagicalScrolls {

    static int[] findScroll(int[][] matrix, int target) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] == target) return new int[]{i, j};
            }
        }
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int[][] matrix = {
            {10, 20, 30},
            {40, 50, 60},
            {70, 80, 90}
        };
        int target = 60;
        int[] pos = findScroll(matrix, target);
        System.out.println("(" + pos[0] + "," + pos[1] + ")"); // Output: (1,2)
    }
}
