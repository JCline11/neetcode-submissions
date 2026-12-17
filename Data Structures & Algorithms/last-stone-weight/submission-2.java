class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int stone : stones){
            pq.offer(-stone);
        }

        while(pq.size() > 1){
            int stone1 = pq.poll();
            int stone2 = pq.poll();
            if (stone2 > stone1){
                pq.offer(stone1 - stone2);
            }
        }
        pq.offer(0);
        return Math.abs(pq.peek());
    }
}
