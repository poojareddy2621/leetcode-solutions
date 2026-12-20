class Solution {
    public long subArrayRanges(int[] nums) {
        int n=nums.length;
        long count=0;
        for(int i=n-1;i>=0;i--){
            int min=nums[i];
            int max=nums[i];
            for(int j=i-1;j>=0;j--){
                min=Math.min(min,nums[j]);
                max=Math.max(max,nums[j]);
                count+=(long)(max-min);
            }
        }
        return count;
    }
}