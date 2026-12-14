class Solution {
    public int maxArea(int[] heights) {
        int volume;
        int i=0;
        int j=heights.length-1;
        int maximum=0;
        while(i<j){
                volume=(j-i)*Math.min(heights[j],heights[i]);
                if(volume>=maximum) maximum = volume;
                if(heights[i]<heights[j]) i++;
                else j--;
        }
          return maximum;
    }
}
