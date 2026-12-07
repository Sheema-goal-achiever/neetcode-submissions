class Solution {
    public int lengthOfLongestSubstring(String s) {
        ArrayList<Character> al = new ArrayList<>();
        if(s.length()==0) return 0;
        int max=Integer.MIN_VALUE;
        for(char c:s.toCharArray())
        {
            while(al.contains(c))
            {
                al.remove(0);
            }
            al.add(c);
            max=Math.max(max,al.size());
        }

        return max;
    }
}
