public class Latoccurence {
    static int lastocc(int[] arr,int target){
        int n = arr.length;
        int st =0;
        int end = n-1;
        int lo = -1;
        while(st <= end){
            int mid = st+(end-st)/2;
            if(arr[mid] == target){
                lo = mid;
                st = mid+1;
            }
            else if(arr[mid] > target){
                end = mid-1;
            }
            else{
                st = mid+1;
            }
        }
        return lo;

    }
    static void main() {
        int[] a = {1,2,2,2,2,3,4,5};
        int target =2;
        System.out.println(lastocc(a, target));

    }
}
