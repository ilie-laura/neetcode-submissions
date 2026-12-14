class Solution {
    public int trap(int[] height) {
        int i=0;
        int j= height.length-1;
        int maxi=0;
        int maxj=0;
        int sum=0;
        while(i<j){
            if(height[i]<height[j]){
                if(height[i]>=maxi) maxi=height[i];
                else {
                    sum += maxi - height[i]; 
                }
                i++;
            }
            else{
                if(height[j]>=maxj) maxj=height[j];
                else {
                    sum += maxj - height[j]; 
                }
                j--;
            }
        }
       return sum;
    }
}
