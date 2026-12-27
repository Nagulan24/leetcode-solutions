class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        List<Integer> less_arr = new ArrayList<>();
        List<Integer> equal_arr = new ArrayList<>();
        List<Integer> lar_arr = new ArrayList<>();

        int index =0;

        for(int i=0;i<nums.length;i++){
            if(nums[i]>pivot){
                lar_arr.add(nums[i]);

            }
            else if(nums[i]<pivot){
                less_arr.add(nums[i]);
                
            }
            else{
                equal_arr.add(nums[i]);
                
            }
        }

        for(int j=0;j<less_arr.size();j++){
            nums[index] = less_arr.get(j);
            index++;
        }

        for(int k=0;k<equal_arr.size();k++){
            nums[index] = equal_arr.get(k);
            index++;

        }
         for(int j=0;j<lar_arr.size();j++){
            nums[index] = lar_arr.get(j);
            index++;

        }
return nums;
          }
}