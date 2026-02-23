import java.util.HashSet;
import java.util.Set;

class Solution {
    public boolean hasAllCodes(String s, int k) {
        if (s.length() < k) {
            return false;
        }
        int limit = (1 << (k)) - 1;

        Set<Integer> set = new HashSet<>();
        int i = s.length() - 1;
        int cur = 0;
        int j = 0;
        while (j != k) {
            if (s.charAt(i) == '1') {
                cur |= 1 << j;
            }
            j++;
            i--;
        }
        set.add(cur);

        for (; i >= 0; i--) {
            cur >>= 1;

            if (s.charAt(i) == '1') {
                cur |= 1 << k - 1;
            }

            set.add(cur);

        }

        for (int t = 0; t <= limit; t++) {
            if (!set.contains(t)) {
                return false;
            }
        }

        return true;

    }
}