class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }
        Map<Character, Integer> map = new HashMap<>();
        Map<Character, Integer> nmap = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            if (map.containsKey(s.charAt(i))) {
                map.put(s.charAt(i), map.get(s.charAt(i)) + 1);
            } else if (!map.containsKey(s.charAt(i))) {
                map.put(s.charAt(i), 1);
            }
            if (nmap.containsKey(t.charAt(i))) {
                nmap.put(t.charAt(i), nmap.get(t.charAt(i)) + 1);
            } else if (!nmap.containsKey(t.charAt(i))) {
                nmap.put(t.charAt(i), 1);
            }
        }
        for (Character i : map.keySet()) {
            if (!map.get(i).equals(nmap.get(i))) {
                return false;
            }
        }
        return true;
    }
}
