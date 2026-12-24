class Solution {
    public int[] replaceElements(int[] arr) {
        int last = arr.length - 1;
        int lastLargest = arr[last];
        arr[last] = -1;
        for(int i = last - 1; i >= 0; i--){
            int num = arr[i];
            arr[i] = lastLargest;
            if (num > lastLargest){
                lastLargest = num;
            }
        }
        return arr;
    }
}