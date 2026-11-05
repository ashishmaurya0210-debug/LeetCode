class Solution {
    public int trap(int[] height) {
        int n = height.length;

        int[] leftMax = new int[n];
        int[] rightMax = new int[n];

        leftMax[0] = height[0];
        rightMax[n-1] = height[n-1];

        int maxLeft = height[0];
        for(int i = 1 ; i < height.length ; i++) {
            if(height[i] <= maxLeft) {
                leftMax[i] = maxLeft;
            } else {
                maxLeft = height[i];
                leftMax[i] = maxLeft;
            }
        }

        int maxRight = height[n-1];
        for(int i = n-2 ; i >= 0 ; i--) {
            if(height[i] <= maxRight) {
                rightMax[i] = maxRight;
            } else {
                maxRight = height[i];
                rightMax[i] = maxRight;
            }
        }

        int waterContent = 0;
        for(int i = 0 ; i < n ; i++) {
            waterContent = waterContent + Math.min(leftMax[i] , rightMax[i]) - height[i];
        }

        return waterContent;

    }
}