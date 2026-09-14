class Solution {
    public int computeArea(int ax1, int ay1, int ax2, int ay2, int bx1, int by1, int bx2, int by2) {
        int l1 = Math.abs(ax1 - ax2);
        int b1 = Math.abs(ay1 - ay2);

        int l2 = Math.abs(bx1 - bx2);
        int b2 = Math.abs(by1 - by2);

        int a1 = l1 * b1;
        int a2 = l2 * b2;

        int cx1 = Math.max(ax1 , bx1);
        int cx2 = Math.min(ax2 , bx2);
        int cy1 = Math.max(ay1 , by1);
        int cy2 = Math.min(ay2 , by2);

        // int cl1 = Math.abs(cx1 - cx2);
        // int cl2 = Math.abs(cy1 - cy2);

        int ca = 0;

        if(cx1 < cx2 && cy1 < cy2) {
            int cl1 = cx2 - cx1;
            int cl2 = cy2 - cy1;

            ca = cl1 * cl2;
        }

        return a1 + a2 - ca;
    }
}