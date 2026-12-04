class Solution {
    public boolean isPowerOfThree(int n) {
       boolean x =  power(n,1);
       return x;
    }
    public boolean power(int n,long three){
        if(three>n)
        return false;
        if(n==three)
        return true;

        return power(n,three*3);
    }
}