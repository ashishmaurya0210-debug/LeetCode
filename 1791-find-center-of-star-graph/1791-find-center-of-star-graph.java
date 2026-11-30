class Solution {
    public int findCenter(int[][] edges) {
        int[] edge1 = edges[0];
        int[] edge2 = edges[1];


        int num1 = edge1[0];
        int num2 = edge1[1];
        int num3 = edge2[0];
        int num4 = edge2[1];

        if(num1 == num3) {
            return num1;
        }

        if(num1 == num4) {
            return num1;
        }

        return num2;
    }
}