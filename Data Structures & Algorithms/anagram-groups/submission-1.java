class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String,List<String>> map = new HashMap<>();

        for(String s:strs)
        {
            int freq[] = new int[26];

            for(int c:s.toCharArray())
            freq[c-'a']++;

            String a = Arrays.toString(freq);
            map.putIfAbsent(a,new ArrayList<>());

            map.get(a).add(s);
        }

        return new ArrayList<>(map.values());

    }
}
