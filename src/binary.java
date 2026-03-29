public class binary {
    static boolean binarysearch(int[] arr,int target ){
        int n = arr.length;
        int st =0;
        int end = n-1;


        while(st <= end){
            int mid = (st+end)/2;
            if(arr[mid] == target){
                return true;
            }
            else if(arr[mid] > target){
                end = mid-1;
            }
            else{
                st = mid+1;
            }
        }
        return false;

    }
    static void main() {
        int[] a = {1,2,3,4,5};
        int target =0;
        while(target != 10){
            System.out.println(binarysearch(a, target));
            target++;
        }

    }
}
