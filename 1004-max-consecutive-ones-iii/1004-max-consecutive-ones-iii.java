class Solution {
    public int longestOnes(int[] nums, int k) {
        int left = 0;
        int max = 0;
        Queue<Integer> zeros = new LinkedList<>();
        for(int i =0; i<nums.length; i++){
            if(nums[i]==0){
                zeros.offer(i);
            }
            if(zeros.size()>k)left = zeros.poll()+1;
            max = Math.max(i-left+1, max);
        }
        return max;
    }
}