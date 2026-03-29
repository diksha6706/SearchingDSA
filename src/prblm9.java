public class prblm9 {
    static int findpeak(int[] a){
        int n = a.length;
        int st =0;
        int end = n-1;
        while(st <= end){
          int mid = st + (end - st)/2;
          if((mid == 0 || a[mid] > a[mid-1]) && (mid == n-1 || a[mid] > a[mid+1])){
              return mid;
          }
          if(a[mid] < a[mid+1]){
              st = mid+1;
          }
          else{
              end = mid-1;
          }

        }
        return -1;
    }
    static void main() {
        int[] a = {2,4,10,7,3,1,0};
        System.out.println(findpeak(a));

    }
}
