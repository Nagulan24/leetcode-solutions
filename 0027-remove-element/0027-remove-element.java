class Solution {
    public int removeElement(int[] nums, int val) {
        int read =0;
        int write = nums.length-1;

        
        while(read<=write){
            if(val == nums[read]){
                int temp = nums[read];
                nums[read]= nums[write];
                nums[write]= temp;

                write--;
            }
            else{
                read++;
            }
        }
        
        return read;
        
    }
}