class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freq = new HashMap<>();
        int[] result = new int[k];

        for(int element: nums) {
            freq.putIfAbsent(element, 0);
            Integer count = freq.get(element);
            freq.put(element, (int)count + 1);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) ->  Integer.compare(b[0], a[0])
        );

        for(var key : freq.keySet()) {
            pq.add(new int[] {freq.get(key), key});
        }

        for(int i = 0; i < k ; i++) {
            int[] res = pq.poll();
            result[i] = res[1];
        }

        return result;

    }
}
