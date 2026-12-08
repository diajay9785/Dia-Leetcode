class Solution {
    public int minimumAverageDifference(int[] nums) {
        long total=0;
        for(int num:nums){
            total+=num;
        }
        long prefix=0;
        long mindiff=Long.MAX_VALUE;
        int result=0;
        for(int i=0;i<nums.length;i++){
            prefix+=nums[i];
            long leftavg=prefix/(i+1);
            long rightavg=0;
            if(i!=nums.length-1){
                rightavg=(total-prefix)/(nums.length-i-1);
            }
            long diff=Math.abs(leftavg-rightavg);
            if(mindiff>diff){
                mindiff=diff;
                result=i;
            }
        }
        return result;
    }
}
        