class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        int count = 0;
        List<Integer> list = new ArrayList<>();

        for(int i=0;i<n;i++){
            if(i==0 || nums[i]!=nums[i-1]){
                count = 0;
            }
            count+=1;
            if(count == (n/3)+1){
                list.add(nums[i]);
            }
        }
        return list;
    }
}