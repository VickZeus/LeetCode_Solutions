class Solution {
    public String replaceDigits(String s) {
        char ch=s.charAt(0),temp;
        StringBuilder ans=new StringBuilder();
        for(int i=0;i<s.length();i++){
            temp=s.charAt(i);
            if((int)temp>=97 && (int)temp<=122){
                ch=temp;
                ans.append(ch);
            }
            else{
                int freq=s.charAt(i)-'0';
                ans.append((char)(ch+freq));
            }
        }
        return ans.toString();
    }
}