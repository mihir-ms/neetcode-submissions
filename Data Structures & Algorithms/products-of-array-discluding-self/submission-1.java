class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] prev = new int[nums.length];
        int[] post = new int[nums.length];
        prev[0] = 1;
        post[nums.length-1] = 1;
        
        for(int i=1; i<nums.length; i++) {
            prev[i] = prev[i-1] * nums[i-1];
        }

        for(int i=nums.length-2; i>=0; i--) {
            post[i] = post[i+1] * nums[i+1];
        }

        int[] op = new int[nums.length];
        for(int i=0; i<nums.length; i++) {
            op[i] = prev[i] * post[i];
        }
        return op;
    }
}  
