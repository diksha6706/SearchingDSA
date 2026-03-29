public class prblm6 {
    static boolean search(int[][] a, int target){
        int n = a.length;
        int m = a[0].length;
        int st = 0;
        int end = n*m-1;
        while(st <= end){
            int mid = st + (end - st)/2;
            int midelt = a[mid/m][mid%m];
            if(midelt == target){
                return true;
            }
            if(target < midelt){
                end = mid -1;
            }
            else{
                st = mid+1;
            }
        }
        return false;
    }
    static void main() {
        int[][] a = {{1,3,5,7}, {10, 11, 16, 20}, {23, 30, 34, 60}};
        int target = 9;
        System.out.println(search(a, target));

    }
}
