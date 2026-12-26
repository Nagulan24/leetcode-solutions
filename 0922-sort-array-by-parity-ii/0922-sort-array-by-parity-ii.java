class Solution {
    public int[] sortArrayByParityII(int[] nums) {
         int evenindex =0;
         int oddindex =1;

         int[] arr = new int[nums.length];

         for (int i=0;i<nums.length;i++){
            if(nums[i]%2==0){
                arr[evenindex] = nums[i];
                evenindex+=2;

            }
            else {
                arr[oddindex] = nums[i];
                oddindex+=2;
            }
         }
         return arr;
    }
}
