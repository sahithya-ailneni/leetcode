class Solution {
    public String reverseWords(String s) {
        int start=0,i=0;
        String str="";
        while(i<s.length()){
            if(i==s.length()-1 || s.charAt(i+1)==' '){
                int end=i;
                for(int j=end;j>=start;j--){
                    str+=s.charAt(j);
                }
                str+=' ';
                start=i+2;
            }
            i++;
        }
         String st=str.trim();
        return st;
    }
}