class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        HashSet<List<Integer>> set = new HashSet<>();

        for(int i=0; i<nums.length; i++){
            HashSet<Integer> inner = new HashSet<>();
            for(int j=i+1; j<nums.length; j++){
                if(inner.contains(-nums[i]-nums[j])){
                    List<Integer> temp = new ArrayList<>();
                    temp.addAll(Arrays.asList(nums[i], nums[j], -nums[i]-nums[j]));
                    set.add(temp);
                }
                inner.add(nums[j]);
            }
        }
        List<List<Integer>> list = new ArrayList<>(set);
        return list;
    }
}