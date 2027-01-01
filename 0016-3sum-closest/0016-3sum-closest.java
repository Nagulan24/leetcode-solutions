class Solution {
    public int threeSumClosest(int[] nums, int target) {

        int closet =nums[0]+nums[1]+nums[2];

        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                for(int k=j+1;k<nums.length;k++){

                    int sum = nums[i]+nums[j]+nums[k];

                    int currentDiff = Math.abs(sum-target);

                    int closetDiff =  Math.abs(closet -target);
                    

                    if(currentDiff < closetDiff){
                        closet = sum;
                    }
                    
                }
            }
        }
        return closet;
    }
}