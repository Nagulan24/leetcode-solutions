class Solution {
    public int removeDuplicates(int[] nums) {

        int k=1;
        int slow =0;

        for(int fast =1;fast<nums.length;fast++){
            if(nums[slow]!=nums[fast]){
                nums[slow+1]=nums[fast];
                slow++;
                k++;
            }
        }
        return k;
    }
}