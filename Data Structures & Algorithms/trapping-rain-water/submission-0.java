class Solution {
    public int trap(int[] height) {

        int n = height.length;

        int waterContent = 0;
        int[] leftMax = getLeftMax(height);
        int[] rightMax = getRightMax(height);

        for(int i = 1; i<n-1; i++)
        {
            int h = Math.min(leftMax[i-1] , rightMax[i+1]) - height[i];
            if(h <0)
            {
                h = 0;
            }

            waterContent += h;
           
        }

        return waterContent;
        

    }

    public int[] getLeftMax(int[] A)
    {
        int n = A.length;
        int[] leftMax = new int[n];
        leftMax[0] = A[0];

        for(int i = 1; i<n; i++)
        {
            leftMax[i] = Math.max(A[i] , leftMax[i-1]);
        }

        return leftMax;
    }

    public int[] getRightMax(int[] A)
    {
        int n = A.length;
        int[] rightMax = new int[n];
        rightMax[n-1] = A[n-1];
        for(int i = n-2; i>=0; i--)
        {
            rightMax[i] = Math.max(rightMax[i+1] , A[i]);
        }

        return rightMax;
    }
}
