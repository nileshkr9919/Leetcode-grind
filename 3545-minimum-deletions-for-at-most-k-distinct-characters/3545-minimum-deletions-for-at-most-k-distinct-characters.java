class Solution {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> map = new HashMap<>();

        for (char ch : s.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        if (map.size() <= k) {
            return 0;
        }

        PriorityQueue<Integer> minHeap = new PriorityQueue<>(map.values());

        int deletions = 0;
        int distinctChars = map.size();

        while (distinctChars > k) {
            deletions += minHeap.poll();
            distinctChars--;
        }

        return deletions;
    }
}