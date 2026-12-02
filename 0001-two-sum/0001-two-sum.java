class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> mp = new HashMap<>();
        int n = nums.length;

        for(int i=0;i<n;i++){
            int curr=target-nums[i];
            if(mp.containsKey(curr)){
                int first = mp.get(curr);
                return new int[]{first,i};
            }else{
                mp.put(nums[i],i);
            }
        }
        return new int[]{-1,-1};
        
    }
}