class Solution {
    public int maxArea(int[] heights) {
        int l=0 , h=heights.length-1 , max = Integer.MIN_VALUE;
        while(l<h)
        {
            int water = Math.min(heights[l],heights[h])*(h-l);
            if(max<water)
            {
                max=water;
            }
            if(heights[l]<heights[h]) l++;
            else if(heights[h]<heights[l]) h--;
            else
            {
                l++;
                h--;
            }
        }

        return max;
    }
}
