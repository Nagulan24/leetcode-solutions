class Solution {
    public int maxArea(int[] height) {

        int left = 0;
        int right =height.length-1;

        int store =0;

        while(left<right){
            int index = right - left ;

            if(height[left]<height[right]){

                int value = height[left]*index;
                store = Math.max(store,value);
                left++;
            }
            else{
                int value = height[right]*index;
                store = Math.max(store,value);
                right--;
            }
        }
       
       return store;
    }
}