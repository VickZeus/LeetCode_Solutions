class Solution {
    public String replaceDigits(String s) {
        char ch=s.charAt(0),temp;
        StringBuilder ans=new StringBuilder(s.length());

        for(int i=0;i<s.length();i++){
            temp=s.charAt(i);
            if(temp>='a' && temp<='z'){
                ch=temp;
                ans.append(ch);
            }
            else{
                ans.append((char)(ch+(s.charAt(i)-'0')));
            }
        }
        return ans.toString();
    }
}