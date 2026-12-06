class Solution {

    public String encode(List<String> strs) {
         StringBuilder sb = new StringBuilder();
         for(String s: strs)
         {
            sb.append(s.length());
            sb.append("#");
            sb.append(s);
         }

         return sb.toString();
    }

    public List<String> decode(String str) {
        List<String> al = new ArrayList<>();

    int i = 0;

    while (i < str.length()) {

        int j = i;

        // Find the delimiter '#'
        while (str.charAt(j) != '#') {
            j++;
        }

        // Extract the length
        int len = Integer.parseInt(str.substring(i, j));

        // Extract the actual string
        String s = str.substring(j + 1, j + 1 + len);

        al.add(s);

        // Move to the next encoded string
        i = j + 1 + len;
    }

    return al;
}

        
    
}
