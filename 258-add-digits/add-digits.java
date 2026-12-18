class Solution {
    public int addDigits(int num) {
        if(num == 0){
            return 0;
        }else{
            int digital_root = 1 +((num-1)%(9));
            return digital_root;
        }
    }
}