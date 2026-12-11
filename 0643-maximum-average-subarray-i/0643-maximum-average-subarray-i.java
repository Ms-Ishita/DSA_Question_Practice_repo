class Solution {
    public double findMaxAverage(int[] nums, int k) {
        double sum =0.0; 
        for(int i =0; i<k; i++){
            sum+=nums[i];
        }
        double max = sum;
        int left = 0;
        int right = k;
        while(right<nums.length){
            sum+=nums[right++];
            sum-=nums[left++];
            max= Math.max(max,sum);
        }
        return max/k;
    }
}