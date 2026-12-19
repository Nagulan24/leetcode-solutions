
class Solution {
    public int trap(int[] height) {
        int unit = 0;

        int left =1;
        int right = height.length-2;

        int leftmax =height[0];
        int rightmax= height[height.length-1];
       
        while(left<=right){
            if(leftmax <= rightmax){
                if(leftmax < height[left]){
                    leftmax = height[left];
                }

                unit += leftmax - height[left];
                left++;
            }

            else{
                if(rightmax < height[right]){
                    rightmax = height[right];
                }

                unit+= rightmax - height[right];
                right--;
            }

        }
        

        
        return unit;
    }
}