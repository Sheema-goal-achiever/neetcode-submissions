class Solution {
    public String minWindow(String s, String t) {
        if(t.length() > s.length()) return "";

        int need[] = new int[128];
        int window[] = new int[128];
        int required =0, formed=0, min=Integer.MAX_VALUE, left=0, start=0;  
        for(char c:t.toCharArray()) need[c]++;

        for(int i:need) if(i>0) required++;

        for(int i=0;i<s.length();i++)
        {
            char ch = s.charAt(i);
            window[ch]++;

            if(need[ch]>0 && need[ch]==window[ch])
            {
               formed++;

            }
            
            while(formed==required)
            {
                int len = i-left+1;
                if(len<min)
                {
                    min=len;
                    start=left;
                }
            

            char lc = s.charAt(left);

            if(need[lc]>0 && need[lc]==window[lc])
            formed--;

            window[lc]--;
            left++;

            }

        }
        if(min==Integer.MAX_VALUE) return "";

        return s.substring(start,start+min);

    }
}
