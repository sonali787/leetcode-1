class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> res = new ArrayList<>();
        int n = nums.length;
        Arrays.sort(nums);

        for(int i=0;i<n-2;i++){
            if(i>0 && nums[i-1]==nums[i]){
                continue;
            }
           int x = nums[i];

           int left = i+1;
           int right=n-1;
           while(left<right){
              int y = nums[left];
              int z = nums[right];

              int sum = x+y+z;
              if(sum == 0){
                res.add(List.of(x, y, z));
                while(left<right && nums[left]==nums[left+1]){
                    left++;
                }

                while(left<right && nums[right]==nums[right-1]){
                    right--;
                }
                left++;
                right--;
              }else if(sum>0){
                right--;
              }else{
                left++;
              }
           }
        }

        return res;
    }
}