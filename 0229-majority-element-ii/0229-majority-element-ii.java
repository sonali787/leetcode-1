class Solution {
    public List<Integer> majorityElement(int[] nums) {
         int count1=0;
       int count2=0;
       int n = nums.length;
       int candidate1=0;
       int candidate2=0;

       for(int ele:nums ){
           if(ele==candidate1){
            count1++;
           }else if(ele == candidate2){
             count2++;
           }else if(count1==0){
              candidate1=ele;
              count1=1;
           }else if(count2==0){
            candidate2=ele;
            count2=1;
           }else{
            count1--;
            count2--;
           }
       }

        count1 = 0;
        count2 = 0;
         for (int num : nums) {
            if (num == candidate1) count1++;
            else if (num == candidate2) count2++;
        }

        List<Integer> result = new ArrayList<>();

        if (count1 > nums.length / 3) result.add(candidate1);
        if (count2 > nums.length / 3) result.add(candidate2);

        return result;
    }
}