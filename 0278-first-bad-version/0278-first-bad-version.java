/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int low=1;
        int heigh=n;
        int mid=0;
      while(low<=heigh){
         mid = low+(heigh-low)/2;
        if(isBadVersion(mid)==true){
            heigh=mid;
            if(isBadVersion(heigh)==true && low>=heigh){
                return mid;
            }
        }
        if(isBadVersion(mid)==false){
            low=mid+1;
            if(isBadVersion(low)==false && low>=heigh){
                return mid;
            }
        }
      
      }
      return mid;
        
        
    }
}