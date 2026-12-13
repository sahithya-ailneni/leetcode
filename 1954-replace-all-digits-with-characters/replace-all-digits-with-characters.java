class Solution {
    public String replaceDigits(String s) {
        String str="";
        char c[]=s.toCharArray();
        char ch[]={'a','b','c','d','e','f','g','h','i','j','k','l','m','n','o','p','q','r','s','t','u','v','w','x','y','z'};
        for(int i=0;i<c.length;i++){
            if(Character.isDigit(c[i])){
                int index = (c[i - 1] - 'a') + (c[i] - '0');
                c[i]=ch[index];
            }
           str+=c[i];
        }
        return str;
    }
}