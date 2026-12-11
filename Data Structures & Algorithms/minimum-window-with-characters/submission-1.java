class Solution {
    public String minWindow(String s, String t) {
        if(t.length() > s.length()) return "";

        int need[] = new int[128];
        int window[] = new int[128];
        int required=0 , formed = 0, min=Integer.MAX_VALUE , left=0 , start=0;

        for(char c:t.toCharArray()) need[c]++;
        for(int i:need) if(i>0) required++;

        for(int i=0;i<s.length();i++)
        {
            char ch = s.charAt(i);
            window[ch]++;

            if(need[ch]>0 && need[ch]==window[ch])
            formed++;

            while(left <= i && formed==required)
            {
                int len = i-left+1;
                if(min>len)
                {
                    min=len;
                    start=left;
                }


                char c = s.charAt(left);
                if(need[c]>0 && need[c]==window[c]) formed--;

                window[c]--;
                left++;
        }
        }

        return min==Integer.MAX_VALUE?"":s.substring(start,start+min);
    
}
}