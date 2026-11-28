class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> map = new HashMap<>();
        Set<String> set = new HashSet<>();
        
        // Pass 1: Find all unique sorted keys
        for (String s : strs) {
            int[] alph = new int[26];
            for (int i = 0; i < s.length(); i++) {
                alph[s.charAt(i) - 'a']++;
            }
            String sorted = "";
            for (int i = 0; i < 26; i++) {
                for (int j = 0; j < alph[i]; j++) {
                    sorted += (char) ('a' + i);
                }
            }
            set.add(sorted);
        }

        // Initialize map entries
        for (String s : set) {
            map.put(s, new ArrayList<>());
        }

        // Pass 2: Populate the map (fixed scoping and loop structure)
        for (String s : strs) {
            int[] alph = new int[26];
            for (int i = 0; i < s.length(); i++) {
                alph[s.charAt(i) - 'a']++;
            }
            
            String sorted = "";
            for (int i = 0; i < 26; i++) {
                for (int j = 0; j < alph[i]; j++) {
                    sorted += (char) ('a' + i);
                }
            }
            map.get(sorted).add(s);
        }

        // Fixed: Used ArrayList instead of List interface, and added () to keySet()
        List<List<String>> answer = new ArrayList<>();
        for (String x : map.keySet()) {
            answer.add(map.get(x));
        }
        return answer;
    }
}