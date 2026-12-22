class Solution {
    public int removeDuplicates(int[] nums) {
        
        int[] arr = new int[nums.length];

        int index =0;
        arr[index]=nums[0];
        index=1;

        int count =1;

        for(int i=1 ;i<nums.length;i++){
            if(nums[i]==nums[i-1]){
                count++;
            }
            else{
                count=1;
            }

            if(count<=2){
                arr[index]=nums[i];
                index++;
            }
        }
        for(int i =0;i<nums.length;i++){
            nums[i]=arr[i];
        }
    return index;
    }
}
    
