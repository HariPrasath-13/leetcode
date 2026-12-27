class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int index=0;
        int max=Integer.MIN_VALUE;
        for(int i=0;i<arr.length;i++){
            if(max<arr[i]){
                max=arr[i];
                index=i;
            }
        }
        return index;
        
    }
}