class Solution {
    public String bestHand(int[] ranks, char[] suits) {
        Set<Character> s= new HashSet<>();
        for(char i:suits) s.add(i);
        if(s.size()==1) return "Flush";
        int maxC=0;
        HashMap<Integer,Integer> h= new HashMap<>();
        for(int i:ranks) h.put(i,h.getOrDefault(i,0)+1);
        for(Integer i:h.keySet()) maxC=Math.max(maxC,h.get(i));
        if(maxC>=3) return "Three of a Kind";
        else if(maxC==2) return "Pair";
        else return "High Card";
    }
}