class Solution {
    public void moveZeroes(int[] nums) {

        int pos=0;
        int zero=0;

        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
                nums[pos]=nums[i];
                pos++;
            }
            else{
                zero++;
            }
        }
        while(zero>0){
            nums[nums.length-zero] =0;
            zero--;
        }
    }
}
        