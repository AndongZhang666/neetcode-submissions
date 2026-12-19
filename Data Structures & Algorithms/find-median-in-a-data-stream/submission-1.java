class MedianFinder {
    double median;
    int total;
    List<Integer> nums;

    public MedianFinder() {
        this.median = 0;
        this.total = 0;
        this.nums = new ArrayList<>();
    }
    
    public void addNum(int num) {
        if (nums.size() > 0){
            boolean added = false;
            int pre = Integer.MIN_VALUE;
            for(int i = 0; i < nums.size(); i++){
                int cur = nums.get(i);
                if (pre <= num && cur >= num){
                    nums.add(i, num);
                    added = true;
                    break;
                }
                pre = cur;
            }
            if (!added) nums.add(num);
        } else nums.add(num);
        this.total += 1;
        if (total % 2 == 1){
            this.median = nums.get(total / 2);
        } else {
            this.median = (nums.get(total / 2) + nums.get(total / 2 - 1)) / 2.0d;
        }
    }
    
    public double findMedian() {
        return this.median;
    }
}
