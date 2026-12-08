class Solution {
    public int minimumAverageDifference(int[] nums) {
        long[] prefix = new long[nums.length];
        prefix[0] = nums[0];
        for(int i=1;i<nums.length;i++){
            prefix[i]=nums[i]+prefix[i-1];
        }
        if(nums.length==1)
            return 0;
        int l = nums.length - 1, ind = 0;
        long avg = Long.MAX_VALUE;
        for(int i = 0;i<nums.length;i++){
            long t = prefix[i] /(i+1);
            long s = 0;
            if(i != l)
            s = (prefix[l]-prefix[i])/(l-i);
            s = Math.abs(t-s);
            if(s < avg){
                avg = s;
                ind = i;
            }
        }
        return ind;
    }
}