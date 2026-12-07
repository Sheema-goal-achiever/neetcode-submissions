class Solution {
    public int characterReplacement(String s, int k) {
        int freq[] = new int[26];
        int left =0 , max=0,res=0;
        for(int i=0;i<s.length();i++)
        {
            freq[s.charAt(i)-'A']++;
            max=Math.max(max,freq[s.charAt(i)-'A']);

            while((i-left+1)-max>k)
            {
                freq[s.charAt(left)-'A']--;
                left++;
            }

            res=Math.max(res,i-left+1);
        }

        return res;
    }
}
