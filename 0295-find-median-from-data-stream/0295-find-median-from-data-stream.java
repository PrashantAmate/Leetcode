class MedianFinder {
PriorityQueue<Integer> maxH = new PriorityQueue<>(Collections.reverseOrder());
PriorityQueue<Integer> minH = new PriorityQueue<>();
    public MedianFinder() {
        
    }
    
    public void addNum(int num) {
        if(maxH.size()==0) maxH.add(num);
        else{
            if(num<maxH.peek()) maxH.add(num);
            else minH.add(num);
        }
        if(maxH.size()== minH.size()+2)
        minH.add(maxH.poll());
              if (minH.size() > maxH.size())
            maxH.add(minH.poll());
    }
    
      public double findMedian() {
        if (maxH.size() > minH.size())
            return maxH.peek();          

        return (maxH.peek() + minH.peek()) / 2.0; 
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */