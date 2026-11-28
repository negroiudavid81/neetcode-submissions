class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map <Integer, Integer> count = new HashMap<>();
        for (int i : nums){
            if (!count.containsKey(i)){
                count.put(i, 1);
            }
            else{
                count.put(i,count.get(i)+1);
            }
        }
        int[] answer = new int [k];
        for (int i = 0; i < k; i++){
            Map.Entry<Integer, Integer> maxEntry = Collections.max(
                count.entrySet(),
                Map.Entry.comparingByValue());
            answer[i] = maxEntry.getKey();
            count.remove(maxEntry.getKey());
        }
        return answer;
    }
}

