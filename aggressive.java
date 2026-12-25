
import java.util.Arrays;

public class aggressive {

    public static boolean isvalid(int stalls[], int k, int mindis) {
        int cowcount = 1;
        int lastpos = 0;
        for (int idx = 0; idx < stalls.length; idx++) {
            if (stalls[idx] - stalls[lastpos] >= mindis) {
                cowcount++;
                lastpos = idx;
                if (cowcount == k) {
                    return true;

                }

            }

        }
        return false;
    }

    public static int aggressivecow(int stalls[], int k) {
        Arrays.sort(stalls);
        int n = stalls.length;
        int s = 0;
        int e = stalls[n - 1] - stalls[0];
        int ans = -1;
        while (s <= e) {
            int mid = s + (e - s) / 2;
            if (isvalid(stalls, k, mid)) {
                ans = mid;
                s = mid + 1;
            } else {
                e = mid - 1;
            }
        }
        return ans;

    }

    public static void main(String[] args) {
        int stalls[] = {1, 4, 9, 5, 6};
        int result = aggressivecow(stalls, 3);
        System.out.println(result);

    }

}
