class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());

        for (int stone : stones){
            pq.add(stone);
        }

        while(!pq.isEmpty()){
            int stone1 = pq.poll();
            int stone2;
            if(!pq.isEmpty()){
                stone2 = pq.poll();
            }
            else return stone1;
            pq.add(Math.abs(stone1 - stone2));
        }
        return 0;
    }
}
