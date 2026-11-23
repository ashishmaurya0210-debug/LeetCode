class Solution {
    private void dfs(int[][] image , int sr , int sc , int color , int originalColor) {
        if(sr < 0 || sc < 0 || sr >= image.length || sc >= image[0].length) {
            return;
        } 

        if(image[sr][sc] != originalColor) {
            return;
        }

        image[sr][sc] = color;

        dfs(image , sr + 1 , sc , color , originalColor);
        dfs(image , sr - 1 , sc , color , originalColor);
        dfs(image , sr , sc + 1 , color , originalColor);
        dfs(image , sr , sc - 1 , color , originalColor);
    }

    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        if(image[sr][sc] == color) {
            return image;
        }

        int originalColor = image[sr][sc];

        dfs(image , sr , sc , color , originalColor);
        
        return image;
    }
}