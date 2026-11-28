class Solution {
    public int trap(int[] heights) {
        int maxLeft = 0;
        int maxRight = 0;
        int left = 0;
        int right = heights.length-1; 
        int [] water = new int[heights.length];

        while(left != right){
            if (heights[left] > heights[right]){
                water[right] = Math.max(0,maxRight - heights[right]);
                maxRight = Math.max(heights[right],maxRight);
                right--;
            }
            else{
                water[left] = Math.max(0,maxLeft - heights[left]);
                maxLeft = Math.max(heights[left],maxLeft);
                left++;
            }
        }
        int sum=0;
        for(int i = 0; i < water.length; i++){
            sum += water[i];
        }
        return sum;

    }
}
//            maxLeft = Math.max(heights[left], maxLeft);     

// what happens when we meet in the middle?