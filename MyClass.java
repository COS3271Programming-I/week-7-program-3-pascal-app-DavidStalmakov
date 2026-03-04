package projectdavid;

////// Pascal's triangle
public class MyClass {

    public static void main(String[] args){
        int n = 11;
        int[][] triangle = new int[n][n];

        // Step 1: Fill Pascal's triangle
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                if (col == 0 || col == row) {
                    triangle[row][col] = 1;
                } else if (col < row) {
                    triangle[row][col] = triangle[row - 1][col - 1] + triangle[row - 1][col];
                } else {
                    triangle[row][col] = 0;
                }
            }
        }

        // Step 2: Print the full n x n array with zeros
        for (int row = 0; row < n; row++) {
            for (int col = 0; col < n; col++) {
                System.out.print(triangle[row][col] + "\t");
            }
            System.out.println();
        }
    }
}