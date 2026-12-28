class Solution {
    public void nextPermutation(int[] arr) {
        int n=arr.length;
        int i=n-2;

        while(  i>=0 && arr[i]>=arr[i+1]){
            i--;
        }

        if(i>=0){
            int j=n-1;

            while(arr[j] <= arr[i]){
                j--;
            }
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
        }

        int sart=i+1;
        int end=n-1;

        while(sart<end){
            int temp=arr[sart];
            arr[sart]=arr[end];
            arr[end]=temp;

            sart++;
            end--;
        }
    }
}