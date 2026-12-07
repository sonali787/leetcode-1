class Solution {
    public List<Integer> majorityElement(int[] nums) {
         int n = nums.length;
        int target = n/3;
        List<Integer> arr = new ArrayList<>();

        HashMap<Integer,Integer> mp = new HashMap<>();
        for(int i=0;i<n;i++){
            int ele=nums[i];
            if(!mp.containsKey(ele)){
                mp.put(ele,1);
            }else{
                mp.put(ele,mp.get(ele)+1);
            }

            int count= mp.get(ele);
            if(count>target && !arr.contains(ele) ){
                 arr.add(ele);
            }
        }

        return arr;
    }
}