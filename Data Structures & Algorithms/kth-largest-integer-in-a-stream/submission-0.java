class KthLargest {

    List<Integer> lst;
    int index;

    public KthLargest(int k, int[] nums) {
        lst = new ArrayList<>();
        for (Integer num : nums) lst.add(num);
        lst.sort(Comparator.reverseOrder());
        index = k - 1;
    }
    
    public int add(int val) {
        boolean added = false;
        for (int i = 0; i < lst.size(); i++){
            if (val >= lst.get(i)) {
                lst.add(i, val);
                added = true;
                break;
            }
        }
        if (!added) lst.add(val);
        return lst.get(index);
    }
}
