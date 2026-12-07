class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int i=0,j=0;
        Arrays.sort(nums1);
        Arrays.sort(nums2);
        Set<Integer> ans=new HashSet<>();
        while(i<nums1.length && j<nums2.length){
            if(nums1[i]<nums2[j]){
                i++;
            }
            else if(nums2[j]<nums1[i]){
                j++;
            }
            else{
                ans.add(nums1[i]);
                i++;
                j++;
            }
        }
        int res[]=new int[ans.size()];
        int k=0;
        for(int a:ans){
            res[k]=a;
            k++;
        }
        return res;
    }
}