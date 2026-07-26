class Solution {
    public int longestConsecutive(int[] nums) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for(int i=0; i<nums.length; i++) {
            if(nums[i]>max) max=nums[i];
            if(nums[i]<min) min=nums[i];
        }

        int[] track = new int[max-min+1];
        for(int i=0; i<nums.length; i++) {
            int idx = nums[i]-min;
            track[idx] = 1;
        }
        int longest = 0;
        int l = 0;
        for(int i=0; i<track.length; i++) {
            if(track[i]==1) {
                l++;
                if(l>longest) longest = l;
            }
            else l=0;
        }
        return longest;
    }
}
