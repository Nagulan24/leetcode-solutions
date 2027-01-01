class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {

        List<List<Integer>> result = new ArrayList<>();
        int n = nums.length;

        Arrays.sort(nums);

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                int left = j+1;
                int right = nums.length-1;

                while(left<right){
                    long sum = (long) nums[i] + nums[j]+ nums[left] + nums[right];

                    if (sum == target) {

                            List<Integer> quad = Arrays.asList(
                                nums[i], nums[j], nums[left], nums[right]
                            );

                            

                            if (!result.contains(quad)) {
                                result.add(quad);
                            }

                            left++;
                            right--;
                        }
                    else if(sum < target){
                        left++;
                    }
                    else{
                        right--;
                    }
                }
            }
        }

        return result;
    }
}