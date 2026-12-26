
public class ekospoj {

    public static boolean isvalid(int trees[], int m, int maxheight) {
        int totalwoodcollect = 0;
        for (int i = 0; i < trees.length; i++) {
            if (trees[i] > maxheight) {
                int currentwoodcollected = trees[i] - maxheight;
                totalwoodcollect += currentwoodcollected;
            }

        }
        if (totalwoodcollect >= m) {
            return true;

        } else {
            return false;

        }
    }

    public static int maxsawheight(int trees[], int m) {
        int s = 0;
        int maxi = -1;
        for (int i = 0; i < trees.length; i++) {
            if (trees[i] > maxi) {
                maxi = trees[i];

            }

        }
        int ans = -1;
        int e = maxi;
        while (s <= e) {
            int mid = s + (e - s) / 2;
            if (isvalid(trees, m, mid)) {
                ans = mid;
                s = mid + 1;
            } else {
                e = mid - 1;
            }
        }
        return ans;

    }

    public static void main(String[] args) {
        int trees[] = {20, 40, 31, 5, 17};
        int result = maxsawheight(trees, 10);
        System.out.println(result);
    }
}
