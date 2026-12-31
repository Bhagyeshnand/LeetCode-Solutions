class Solution {
    public long maxProduct(int[] nums) {
        int n=nums.length;
        int[] tes=new int[n];
        for(int i=0;i<n;i++){
            tes[i]=Math.abs(nums[i]);
        }
        Arrays.sort(tes);
        long res=tes[n-2]*(tes[n-1]*(100000*1L));
        return res;
    }
}