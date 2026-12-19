class Solution {
    public int compress(char[] chars) {
        StringBuilder sb = new StringBuilder();
        int n = chars.length;
        int i = 0;
        int j = 0;
        if(n==1){
            return 1;
        }
        while(j<n){
            if(chars[i]==chars[j]){j++;}
            else{
                int freq = j-i;
                if(freq==1){
                    sb.append(chars[i]);
                }else{
                    sb.append(chars[i]);
                    sb.append(freq);
                }
                i=j;
            }
        }
        int freq = j-i;
        if(freq==1){
            sb.append(chars[i]);
        }else{
            sb.append(chars[i]);
            sb.append(freq);
        }    
        for(int a =0;a<sb.length();a++){
            chars[a]=sb.charAt(a);
        }
        return sb.length();
    }
}