class Solution {
    public boolean isPalindrome(String s) {
        if(s==" "){
            return true;
        }
        String news = "";
        s=s.toLowerCase();
        for(int i =0;i<s.length();i++){
            int val = (int) s.charAt(i);
            if((val>=65 && val<=90 )|| (val>=97 && val<=122) || ( val>=48 && val<=57)){
                news+=s.charAt(i);
            }
        }
        int i = 0;
        int j= news.length()-1;
        while(i<j){
            if(news.charAt(i)==news.charAt(j)){ i++; j--; }
            else{return false;}
        }
        return true;
    }
}