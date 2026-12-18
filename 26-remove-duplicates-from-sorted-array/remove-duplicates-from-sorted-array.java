class Solution {
    public int removeDuplicates(int[] nums) {
        ArrayList<Integer> copy = new ArrayList<>();
        int i = 0;
        int j = 0;
        while (j<nums.length){
            if(nums[i]==nums[j]){
                j++;
            }else{
                copy.add(nums[i]);
                i=j;
            }
        }
        copy.add(nums[i]);
        for(int a=0;a<copy.size();a++){
            nums[a]=copy.get(a);
        }
        return copy.size();
    }
}