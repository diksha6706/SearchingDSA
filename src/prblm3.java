public class prblm3 {
    static int findmin(int[] arr){
        int st = 0;
        int n = arr.length;
        int end = arr.length-1;
        int ans = -1;
        while(st <= end){
            int mid = st + (end-st)/2;
            if(arr[mid] > arr[n-1]){
                st = mid + 1;
            }
            else if(arr[mid] <= arr[n-1]){
                ans = mid;
                end = mid-1;
            }
        }
        return ans;
    }
    static void main() {
        int[] arr = {4,5,6,7,1,2,3};
        System.out.println(findmin(arr));

    }
}
