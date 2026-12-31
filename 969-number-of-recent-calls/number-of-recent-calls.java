class RecentCounter {
    Deque<Integer> q;

    public RecentCounter() {
        q= new ArrayDeque<>();
    }
    
    public int ping(int t) {
        //step1 : record the request in q
        q.offer(t);
        //remove the invalid request from front of the queue
        while(!q.isEmpty() && q.peek()< t-3000)
        {
            q.poll();
        }

        //now q has only valid request, so total request in per range= q size
        return q.size();

    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */