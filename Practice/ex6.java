
public class ex6 {
    public static void main(String[] args) {
        int[][] matrix = {
            {1, 0, 0, 0, 1},
            {0, 1, 0, 1, 0},
            {0, 0, 1, 1, 0},
            {0, 1, 1, 1, 0},
            {1, 0, 0, 0, 1}
        };

        int count = countPlusShapes(matrix);
        System.out.println("Number of '+' shapes: " + count);
    }

    public static int countPlusShapes(int[][] matrix) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int count = 0;

        // Start from 1 to rows-2 and cols-2 to avoid boundary issues
        for (int i = 1; i < rows - 1; i++) {
            for (int j = 1; j < cols - 1; j++) {
                // Check if center and all four directions are 1
                if (matrix[i][j] == 1 &&
                    matrix[i - 1][j] == 0 &&
                    matrix[i + 1][j] == 0 &&
                    matrix[i][j - 1] == 0 &&
                    matrix[i][j + 1] == 0) {
                    count++;
                }
            }
        }

        return count;
    }
}
