class Solution {
    public int[] rearrangeArray(int[] nums, long k) {
        long sum = 0;
        int n = nums.length;
        for(int x : nums) sum += x;
        if(sum == k) return new int[0];
        Arrays.sort(nums);
        sum = 0;
        int idx = -1;
        for(int i=0;i<n;i++){
            sum += nums[i];
            if(sum == k){
                idx = i;
                break;
            }
        }
        if(idx == -1) return nums;
        for(int j=idx+1;j<n;j++){
            if(nums[j] > nums[idx]){
                int temp = nums[idx];
                nums[idx] = nums[j];
                nums[j] = temp;
                return nums;
            }
        }
        if(nums[0] == nums[n-1]) return new int[0];
        int temp = nums[0];
        nums[0] = nums[n-1];
        nums[n-1] = temp;
        return nums;
    }
}