class Solution {
    public long maxProduct(int[] nums) {
        // get the top two |val| values , return |product|*10^5;
        int first=0,second=-1;
        for(int i=1;i<nums.length;i++){
            if(Math.abs(nums[i])>Math.abs(nums[first])){
                second=first;
                first=i;
            }
            else if(second==-1 || Math.abs(nums[i])>Math.abs(nums[second])){
                second=i;
            }
        }
        return (long)Math.abs((long)(nums[first])*nums[second])*100000;
    }
}