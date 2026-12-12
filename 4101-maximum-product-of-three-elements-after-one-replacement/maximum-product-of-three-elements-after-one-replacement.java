class Solution {
    public long maxProduct(int[] nums) {
        long max1=0;
        long max2=0;
        for(int num:nums){
            long av=Math.abs((long) num);
            if(av>max1){
                max2=max1;
                max1=av;
            }
            else if(av>max2){
                max2=av;
            }
        }
        return max1*max2*100000L;
    }
}