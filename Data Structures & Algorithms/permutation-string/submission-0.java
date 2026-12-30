

class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int len1 = s1.length(), len2 = s2.length();
        if (len1 > len2) return false;

        HashMap<Character, Integer> s1Map = new HashMap<>();
        HashMap<Character, Integer> windowMap = new HashMap<>();

        // Build frequency map for s1
        for (char ch : s1.toCharArray()) {
            s1Map.put(ch, s1Map.getOrDefault(ch, 0) + 1);
        }

        // Build initial window map
        for (int i = 0; i < len1; i++) {
            char ch = s2.charAt(i);
            windowMap.put(ch, windowMap.getOrDefault(ch, 0) + 1);
        }

        if (s1Map.equals(windowMap)) return true;

        // Slide the window
        for (int i = len1; i < len2; i++) {
            char inChar = s2.charAt(i);
            char outChar = s2.charAt(i - len1);

            // Add new char to window
            windowMap.put(inChar, windowMap.getOrDefault(inChar, 0) + 1);

            // Remove old char from window
            if (windowMap.get(outChar) == 1) {
                windowMap.remove(outChar);
            } else {
                windowMap.put(outChar, windowMap.get(outChar) - 1);
            }

            if (s1Map.equals(windowMap)) return true;
        }

        return false;
    }
}
