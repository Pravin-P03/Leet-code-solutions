class Solution {
    public int removeDuplicates(int[] arr) {
        int k=1;
        for(int j=1;j<arr.length;j++){
            if(arr[j]!=arr[j-1]){
                arr[k]=arr[j];
                k++;
            }
        }
        return k;
        
    }
}