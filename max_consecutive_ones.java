class Solution {
    public int longestOnes(int[] nums, int k) {
        int l=0,z=0,len=Integer.MIN_VALUE;
        for(int r=0;r<nums.length;r++){
            if(nums[r]==0)
            z++;
            while(z>k){
                if(nums[l]==0)
                z--;
                l++;
            }
            len=Math.max(len,r-l+1);
        }
        return len;
    }
}
