class Solution {
    public int uniqueMorseRepresentations(String[] words) {
        String m[]= {".-","-...","-.-.","-..",".","..-.","--.","....","..",".---","-.-",".-..","--","-.","---",".--.","--.-",".-.","...","-","..-","...-",".--","-..-","-.--","--.."};
        Set<String> s= new HashSet<>();
        for(String i:words){
            StringBuilder sb= new StringBuilder();
            for(char j:i.toCharArray()){
                   sb.append(m[j-'a']);
            }
            s.add(sb.toString());
        }
        return s.size();
    }
}