class Solution {
    public int[] shortestToChar(String s, char c) {
        int n=s.length();
        int r[]=new int[n];
        List<Integer> l= new ArrayList<>();
        for(int i=0;i<n;i++){
            if(s.charAt(i)==c) l.add(i);
        }
        for(int i=0;i<n;i++){
            int min=n;
            for(int j=0;j<l.size();j++){
                min=Math.min(min,Math.abs(i-l.get(j)));
            }
            r[i]=min;
        }
        return r;
    }
}