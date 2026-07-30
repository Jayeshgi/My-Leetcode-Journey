import java.util.*;

class Solution {
    public List<String> findRepeatedDnaSequences(String s) {

        Set<String> set = new HashSet<>();
        Set<String> result = new HashSet<>();

        if (s.length() < 10) {
            return new ArrayList<>();
        }

        StringBuilder sb = new StringBuilder(s.substring(0, 10));

        set.add(sb.toString());

        for (int i = 10; i < s.length(); i++) {

            sb.deleteCharAt(0);        // Remove first character
            sb.append(s.charAt(i));    // Add next character

            String dna = sb.toString();

            if (set.contains(dna)) {
                result.add(dna);
            } else {
                set.add(dna);
            }
        }

        return new ArrayList<>(result);
    }
}