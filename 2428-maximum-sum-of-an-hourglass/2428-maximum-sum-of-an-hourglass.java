class Solution {
    public int maxSum(int[][] grid) {
        int ans = 0;
        int m = grid.length;
        int n = grid[0].length;

        for(int i = 0; i < m - 2; i++) {
            int left = 0;
            int topSum = 0;
            int bottomSum = 0;
            int rodSum = 0;
            int verticalRodPointer = 1;

            //calculating sum for top row
            for(int j = 0; j < 3; j++) {
                topSum += grid[i][j];
            }

            //calculating sum for bottom row
            for(int j = 0; j < 3; j++) {
                bottomSum += grid[i + 2][j];
            }

            //calculating sum for the vertical rod
            rodSum += grid[i+1][verticalRodPointer];

            // System.out.println(topSum + " " + bottomSum + " " + rodSum);
            ans = Math.max(ans, topSum + bottomSum + rodSum);

            for(int j = 0; j < n - 3; j++) {
                topSum -= grid[i][left];
                topSum += grid[i][j+3];

                // System.out.println(grid[i][j+2]);

                bottomSum -= grid[i+2][left++];
                bottomSum += grid[i+2][j+3];

                rodSum -= grid[i+1][verticalRodPointer];

                verticalRodPointer++;

                rodSum += grid[i+1][verticalRodPointer];
            
                // System.out.println(topSum + " " + bottomSum + " " + rodSum);
                ans = Math.max(ans, topSum + bottomSum + rodSum);
            }


        }

        return ans;
    }
}