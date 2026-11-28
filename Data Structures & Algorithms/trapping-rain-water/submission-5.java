class Solution {
    public int trap(int[] heights) {
        int maxLeft = 0;
        int maxRight = 0;
        int left = 0;
        int right = heights.length-1; 
        int sum=0;
    

        while(left != right){
            if (heights[left] > heights[right]){
                sum+= Math.max(0,maxRight - heights[right]);
                maxRight = Math.max(heights[right],maxRight);
                right--;
            }
            else{
                sum+= Math.max(0,maxLeft - heights[left]);
                maxLeft = Math.max(heights[left],maxLeft);
                left++;
            }
        }
        return sum;

    }
}
//            maxLeft = Math.max(heights[left], maxLeft);     

// what happens when we meet in the middle?