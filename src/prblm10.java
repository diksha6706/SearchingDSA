public class prblm10 {
    static boolean isdivisorpossible(int[] arr, int m ,int mach){
        int no = 1;
        int chocolate = 0;
        for(int i=0; i < arr.length; i++){
            if(arr[i] > mach)
        }


    }
    static int choco(int[] a, int m){
        if(a.length < m){
            return -1;
        }
        int ans =0, st = 1, end = (int)1e9;
        while(st <= end){
            int mid = st + (end-st)/2;
            if(isdivisorpossible(a, m, mid))
            {
                ans = mid;
                end = mid-1;

            }
            else{
                st = mid+1;

            }

        }
        return ans;


    }

    static void main() {
        int[] arr = {5,3,1,4,2};
        int m = 3;
        System.out.println(choco(arr, m));
    }
}
