class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {
            int[] count = new int[26];

            for (char ch : strs[i].toCharArray()) {
                count[ch - 'a']++;
            }

            StringBuilder keyBuilder = new StringBuilder();

            for (int c : count) {
                keyBuilder.append(c).append("#");
            }

            String key = keyBuilder.toString();

            if (!map.containsKey(key)) {
                map.put(key, new ArrayList<>());
            }

            map.get(key).add(strs[i]);
        }

        return new ArrayList<>(map.values());
    }
}