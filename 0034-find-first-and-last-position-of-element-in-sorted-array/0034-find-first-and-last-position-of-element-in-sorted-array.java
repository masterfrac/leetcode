class Solution {
    public int[] searchRange(int[] nums, int target) {
        int first=firstOcurrence(nums,target);
        int last=lastOcurrence(nums,target);
        return new int[]{first,last};
    }
    static int firstOcurrence(int nums[],int target){
        int low=0;
        int high=nums.length-1;
        int idx1=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==target){
                idx1=mid;
                high=mid-1;
            }else if(nums[mid]<target){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return idx1;
    }
    static int lastOcurrence(int nums[],int target){
        int low=0;
        int high=nums.length-1;
        int idx2=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==target){
                idx2=mid;
                low=mid+1;
            }else if(nums[mid]<target){
                low=mid+1;
            }else{
                high=mid-1;
            }
        }
        return idx2;
    }
}