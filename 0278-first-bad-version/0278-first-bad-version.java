/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int z =1;
        int end = n;
        int store = n;
        while(z<=end){
            int mid = z+(end-z)/2;
            boolean check = isBadVersion(mid);
            if(check==true)
            {
                store = mid;
                end = mid-1;
            }
            else
            z = mid+1;
        }
        return store;
    }
}