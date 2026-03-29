public class prblm5 {
    static int search(int[] arr, int target){
        int st = 0;
        int n = arr.length;
        int end = n-1;

        while(st <= end){
            int mid = st + (end - st)/2;
            if(arr[mid] == target){
                return mid;
            }
            else if(arr[st] == arr[mid] && arr[end] == arr[mid]){
                st++;
                end--;
            }
            else if (arr[mid] <= arr[end]){
                if(target > arr[mid] && target <= arr[end]){
                    st = mid+1;
                }
                else{
                    end = mid-1;
                }
            }
            else{
                if(target >= arr[st] && target < arr[mid]){
                    end = mid-1;
                }
                else{
                    st = mid+1;
                }
            }

        }
        return -1;
    }
    static void main() {
        int[] arr = {1,1,1,1,1,1,2,3,1,1};
        int target = 2;
        System.out.println(search(arr, target));

    }
}
