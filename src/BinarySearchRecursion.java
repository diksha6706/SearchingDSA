public class BinarySearchRecursion {
    static boolean binarysearch(int[] arr, int target, int st, int end){
        if(st > end){
            return false;
        }
        int mid = (st+end)/2;
        if(arr[mid] == target){
            return true;
        }
        else if(arr[mid] < target){
            return binarysearch(arr, target, mid+1, end);
        }
        else{
            return binarysearch(arr, target, st, mid-1);
        }

    }

    static void main() {
        int[] arr = {1,2,3,4,5};
        int target = 0;
        while(target != 10){
            System.out.println(binarysearch(arr, target, 0, arr.length-1));
            target++;
        }
    }
}
