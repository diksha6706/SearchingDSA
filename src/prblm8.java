public class prblm8 {
    static int srch(int[] a){
        int st = 0;
        int end = a.length-1;
        while(st < end) {
            int mid = st + (end - st) / 2;
            if (a[mid] < a[mid + 1]) {
                st = mid + 1;
            } else {
                end = mid;
            }

        }
        return st;

    }
    static void main() {
        int[] a = {2,4,10,7,3,1,0};
        System.out.println(srch(a));

    }
}
