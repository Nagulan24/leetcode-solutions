class Solution {
    public int[] sortedSquares(int[] nums) {
        int left =0;
        int right = nums.length-1;

        int store =0;

        int arr[] = new int[nums.length];
        int index = nums.length-1;

        if(nums.length<=1){
            int[] square = new int[nums.length];
            square[0]= nums[0]*nums[0];
            return square;
        }
        else{

        while(left<right){
            int val1 = nums[left]*nums[left];
            int val2 = nums[right]*nums[right];

            if(val1 < val2){
                arr[index] = val2;
                right--;
                index--;
                store = nums[left];
            }
            else if(val1 > val2){
                arr[index] = val1;
                index--;
                left++;

                store=nums[right];
            }
            else{
                arr[index]=val1;
                arr[index-1]=val2;
                index-=2;
                left++;
                right--;

                store = nums[left];

                
            }
            
        }
        }
        arr[0]=store*store;
     
        return arr;
    }
}