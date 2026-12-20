class Solution {
    public boolean hasSameDigits(String s) {
        while(s.length()>1 && s.length()!=2){
            StringBuilder sb= new StringBuilder();
            for(int i=1;i<s.length();i++)
                sb.append(String.valueOf((s.charAt(i-1)-'0'+s.charAt(i)-'0')%10));
            s=sb.toString();
        }
        return Integer.parseInt(s)%11==0;
    }
}