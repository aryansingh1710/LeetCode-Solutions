
import java.util.*;

class Solution {
    public List<Integer> findAnagrams(String s, String p) {

        ArrayList<Integer> arr = new ArrayList<>();

        int m = s.length();
        int n = p.length();

        if (n > m) return arr;

        HashMap<Character, Integer> map1 = new HashMap<>();
        HashMap<Character, Integer> map2 = new HashMap<>();

        // Step 1: Frequency map of p
        for (int i = 0; i < n; i++) {
            char ch = p.charAt(i);
            map1.put(ch, map1.getOrDefault(ch, 0) + 1);
        }

        // Step 2: Initial window of s
        for (int i = 0; i < n; i++) {
            char ch = s.charAt(i);
            map2.put(ch, map2.getOrDefault(ch, 0) + 1);
        }

        // Step 3: Check initial window
        if (map1.equals(map2)) {
            arr.add(0);
        }

        // Step 4: Slide window
        for (int right = n; right < m; right++) {

            char incoming = s.charAt(right);
            map2.put(incoming, map2.getOrDefault(incoming, 0) + 1);

            char outgoing = s.charAt(right - n);
            map2.put(outgoing, map2.get(outgoing) - 1);

            if (map2.get(outgoing) == 0) {
                map2.remove(outgoing);
            }

            if (map1.equals(map2)) {
                arr.add(right - n + 1);
            }
        }

        return arr;
    }
}
