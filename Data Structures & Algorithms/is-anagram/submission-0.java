class Solution {
    public boolean isAnagram(String s, String t) {
        int [] sData = new int [26];
        int [] tData = new int [26];

        if (s.length() != t.length()){
            return false;
        }
        int size = s.length();
        for (int i = 0; i < size; i++){
            sData[s.charAt(i) - 'a']++;
            tData[t.charAt(i) - 'a']++;
        }
        return (Arrays.equals(sData,tData));
    }
}
