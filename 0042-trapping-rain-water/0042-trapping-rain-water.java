
class Solution {
    public int trap(int[] height) {
        int unit = 0;

        int left =0;
        int right = height.length-1;

        int leftmax = height[0];
        int rightmax = height[right];

        while(left<=right){
                if(rightmax>= leftmax){
                    int max = Math.max(height[left],leftmax);
                    unit += max - height[left];

                    if(height[left]>leftmax){
                        leftmax =height[left];
                    }
                    left++;
                }
                else{
                    int max = Math.max(rightmax,height[right]);
                    unit += max - height[right];

                    if(height[right]>rightmax){
                        rightmax =height[right];
                    }
                    right--;
                }
        }
        return unit;
    }
}
