class Solution {
    public int[] sortedSquares(int[] nums) {
        int n=nums.length;
        int []square=new int[n];
        for(int i=0;i<nums.length;i++){
            square[i]=nums[i]*nums[i];
        }
        Arrays.sort(square);
        return square;
    }
}