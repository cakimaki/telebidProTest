import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //inputs
        Scanner sc = new Scanner(System.in);
        int N = sc.nextInt();
        int K = sc.nextInt();
        int[] w = new int[N];
        long sum = 0;
        int max = 0;
        for (int i = 0; i < N; i++){
            w[i] = sc.nextInt();
            sum += w[i];
            max = Math.max(max, w[i]);
        }

        //functions

        //done
        // sort array
        Arrays.sort(w);

        //done
        // binary search the arr
        long low = max, high = sum;
        while(low < high){
            long mid = low + (high - low) / 2;
            if(canAsc(w, K, mid)){
                high = mid;
            }else{
                low = mid + 1;
            }
        }
        //output
        System.out.println(low);
    }

    private static boolean canAsc(int[] wAsc, int K, long C) {
        int N = wAsc.length;
        if(C < wAsc[N - 1]) return false; // the fattest doesnt fit.
        boolean[] used = new boolean[N];
        int left = N;

        for(int trip = 0; trip < K && left > 0; trip++){
            long curr = 0;
            for(int i = N - 1; i >= 0; i--){ //from fattest to lightest
                if(!used[i] && curr + wAsc[i] <= C){
                    used[i] = true;
                    curr += wAsc[i];
                    if(--left == 0) break;
                }
            }
        }
        return left == 0;
    }

    //not needed
    private static void reverse(int[] arr) {
        for(int i = 0, j = arr.length -1; i < j;i++,j--){
            int t = arr[i];
            arr[i] = arr[j];
            arr[j] = t;
        }
    }


}