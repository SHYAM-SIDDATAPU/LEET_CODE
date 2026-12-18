class Solution {
    public boolean areOccurrencesEqual(String s) {
        Map<Character,Integer> h= new HashMap<>();
        for(char i:s.toCharArray())
            h.put(i,h.getOrDefault(i,0)+1);
        int count=h.get(s.charAt(0));
        for(Character c:h.keySet()){
            if(h.get(c)!=count) return false;
        }
        return true;
    }
}