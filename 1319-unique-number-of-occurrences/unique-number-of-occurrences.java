class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        Map<Integer, Integer> freq= new HashMap<>();
        for(int num: arr)
        {
            freq.put(num, freq.getOrDefault(num,0)+1);

        }
        Set<Integer> unique= new HashSet<>();
        for(int num:freq.values())
        {
            if(unique.contains(num))
            {
                return false;
            }
            else
            {
                unique.add(num);
            }
        }
        return true;
    }
}