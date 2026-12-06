class Solution {
    public boolean hasDuplicate(int[] nums) {
        ArrayList<Integer> al = new ArrayList<>();
        for(int i:nums)
        {
            if(al.contains(i)) return true;
            al.add(i);
        }

        return false;
    }
}