class Solution {
    public int[] findErrorNums(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int duplicate = 0;
        int  missing =  0;

        for(int x : nums){
            map.put(x, map.getOrDefault(x,0)+1);

        }
        for(int i = 1;i<=nums.length;i++){
            int frequency = map.getOrDefault(i,0);
            if(frequency>1){
                duplicate = i;
            }else if(frequency==0){
                missing =i;
            }
        }
        return new int[]{duplicate,missing};
        
    }
}