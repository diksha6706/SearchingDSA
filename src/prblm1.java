public class prblm1 {
    static int binarysearch(int[] arr,int target ){
        int n = arr.length;
        int st =0;
        int end = n-1;
        int fo = -1;
        while(st <= end){
            int mid = st+(end-st)/2;
            if(arr[mid] == target){
               fo = mid;
               end = mid+1;
            }
            else if(arr[mid] > target){
                end = mid-1;
            }
            else{
                st = mid+1;
            }
        }
        return fo;

    }
    static void main() {
        int[] a = {1,2,2,3,4,5};
        int target =2;
        System.out.println(binarysearch(a, target));
    }
}
