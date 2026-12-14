class Solution {
    public int maxArea(int[] height) {

        int max = 0;
        int left =0;
        int right =height.length-1;

            while(left <right){
                if(height[left] < height[right]){
                    int value = height[left];
                    int index = right-left;
                    int store_value = value*index;

                    if(max <store_value){
                        max = store_value;
                    }
                    left++;
                }
                else{
                    int value = height[right];
                    int index = -(left-right);
                    int store_value = value*index;

                    if(max <store_value){
                        max = store_value;
                    }

                    right--;

                }
            }
        return max;
    }
}