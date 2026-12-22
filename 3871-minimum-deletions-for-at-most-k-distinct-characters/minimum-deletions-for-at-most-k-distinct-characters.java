import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {
        int[] count = new int[26];

        for (char ch : s.toCharArray()) {
            count[ch - 'a']++;
        }

        List<Integer> freq = new ArrayList<>();

        for (int x : count) {
            if (x > 0) {
                freq.add(x);
            }
        }

        Collections.sort(freq);

        int ans = 0;

        for (int i = 0; i < freq.size() - k; i++) {
            ans += freq.get(i);
        }

        return ans;
    }
}