class Solution {
    private void dfs(int[][] image , int sr , int sc , int color , int startColor , boolean[][] visited) {
        if(sr < 0 || sc < 0 || sr >= image.length || sc >= image[0].length || visited[sr][sc] == true || image[sr][sc] != startColor) {
            return;
        }

        visited[sr][sc] = true;
        image[sr][sc] = color;

        dfs(image , sr + 1 , sc , color , startColor , visited);
        dfs(image , sr - 1 , sc , color , startColor , visited);
        dfs(image , sr , sc + 1 , color , startColor , visited);
        dfs(image , sr , sc - 1 , color , startColor , visited);
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if(image[sr][sc] == color) {
            return image;
        }  

        int startColor = image[sr][sc];

        boolean[][] visited = new boolean[image.length][image[0].length];

        dfs(image , sr , sc , color , startColor , visited);

        return image;
    }
}