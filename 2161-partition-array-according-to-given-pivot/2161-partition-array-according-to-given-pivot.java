class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        
        int less_count =0;
        int equal_count =0;
        int lar_count =0;

        for(int i=0;i<nums.length;i++){
            if(nums[i]>pivot){
                lar_count++;
            }
            else if(nums[i]<pivot){
                less_count++;
            }
            else{
                equal_count++;
            }
        }

        int less = 0;
        int equal =less_count;
        int lar = less_count+equal_count;

        int res[] = new int[nums.length];

        for(int i=0;i<nums.length;i++){
            if(nums[i] == pivot){
                res[equal]=nums[i];
                equal++;
            }
            else if(nums[i]<pivot){
                res[less]=nums[i];
                less++;
            }
            else{
                
                res[lar]=nums[i];
                lar++;
            }
        }

            return res;
          }
}