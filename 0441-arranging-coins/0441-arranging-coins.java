class Solution {
    public int arrangeCoins(int n) {
        long m=(long)n;
        return (int)(squareRoot(8*m+1)-1)/2;
    }
    public int squareRoot(long n){
        if(n==0) return 0;
        long low=0;
        long high=n;
        while(low<=high){
            long mid=low+(high-low)/2;
            if(mid==n/mid) return (int)mid;
            else if(mid>n/mid){ 
                high=mid-1;}
            else{
                low=mid+1;
            }
        }
        return (int)high;
    }
}