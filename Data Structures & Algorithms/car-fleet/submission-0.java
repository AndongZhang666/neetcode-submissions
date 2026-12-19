class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        List<float[]> cars = new ArrayList<>();
        for (int i = 0; i < position.length; i++) {
            cars.add(new float[]{position[i], speed[i], ((float) (target - position[i]))/speed[i]});
        }
        cars.sort((x, y) -> Float.compare(y[0], x[0]));
        int fleet = 0;
        float time = 0;
        for (int i = 0; i < position.length; i++){
            if (cars.get(i)[2] > time){
                fleet++;
                time = cars.get(i)[2];
            }
        }
        return fleet;
        
    }
}
