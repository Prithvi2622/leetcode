class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = 0;
        int j=0;
        int k=0;
        int[] copy = new int[m+n];
        while(i<m && j<n){
            if(nums1[i]<nums2[j]){
                copy[k]=nums1[i];
                i++;
            }else{
                copy[k]=nums2[j];
                j++;
            }
            k++;
        }
        while(i<m){
            copy[k++]=nums1[i++];
        }
        while(j<n){
            copy[k++]=nums2[j++];
        }
        for(int a =0;a<m+n;a++){
            nums1[a]=copy[a];
        }
    }
}