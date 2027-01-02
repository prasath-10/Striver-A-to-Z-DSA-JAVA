class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int original = image[sr][sc];
        image[sr][sc] = color;
        int row_length = image.length;
        int col_length = image[0].length;
        int[][] visit = new int[row_length][col_length];
        Queue<int[] > q = new LinkedList<>();
        q.add(new int[]{sr,sc});
        visit[sr][sc] = 1;

        while(q.size() > 0){
            int row = q.peek()[0];
            int col = q.peek()[1];
            q.poll();

            int [] drow = {-1 , 1 , 0 , 0};
            int [] dcol = {0 , 0 ,-1 , 1};

            for(int  i = 0 ; i < 4 ; i++)
            {
                int new_row = row + drow[i];
                int new_col = col + dcol[i];

                if (new_row >= 0 && new_row < row_length && new_col >= 0 && new_col < col_length && visit[new_row][new_col] == 0 && image[new_row][new_col] == original){
                    image[new_row][new_col] = color;
                    visit[new_row][new_col] = 1;
                    q.add(new int[]{new_row , new_col});
                }
            }
        }
        return image;

        
    }
}