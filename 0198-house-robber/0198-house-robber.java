class Solution {
    public int rob(int nums[]) {
        int prev = 0;
        int curr = 0;
        for (int i = 0; i < nums.length; i++) {
            int temp;
            if (prev + nums[i] > curr) {
                temp = prev + nums[i];
            } else {
                temp = curr;
            }
            prev = curr;
            curr = temp;
        }
        return curr;
    }
}
