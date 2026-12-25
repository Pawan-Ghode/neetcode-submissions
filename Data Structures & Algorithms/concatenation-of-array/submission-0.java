class Solution {
    public int[] getConcatenation(int[] nums) {
        int[] ans = new int[2*nums.length];
        for(int i=0; i<nums.length; i++) {
            ans[i] = nums[i];
        }
        int half = ans.length/2;
        for(int i=0; i<nums.length; i++) {
            ans[half] = nums[i];
            half++;
        }
        return ans;
    }
}