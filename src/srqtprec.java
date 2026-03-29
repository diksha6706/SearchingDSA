public class srqtprec {
    static double prec(int x, int precision){
        int st = 0;
        int end = x;
        double ans = 0;
        while(st <= end){
            int mid = st + (end - st)/2;
            if(mid*mid == x){
                ans = mid;
                break;
            }
            if(mid*mid < x){
                st= mid+1;
                ans = mid;
            }
            else{
                end = mid-1;
            }
        }
        double inc = 0.1;
        for(int i=0; i<precision; i++){
            while(ans * ans <=x){
                ans += inc;
            }
            ans -= inc;
            inc /= 10;
        }
        return ans;

    }
    static void main(String[] args) {
        int x = 10;
        int precision = 3;
        double result = prec(x, precision);
        System.out.printf("%.3f",result);

    }
}
