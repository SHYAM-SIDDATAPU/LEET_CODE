class Solution {
    public String trimTrailingVowels(String s) {
        StringBuilder sb= new StringBuilder();
        String s1="aeiou";
        for(int i=s.length()-1;i>=0;i--){
            if(s1.indexOf(s.charAt(i))!=-1 && sb.length()==0) continue;
            else sb.append(s.charAt(i));
        }
        return sb.reverse().toString();
    }
}