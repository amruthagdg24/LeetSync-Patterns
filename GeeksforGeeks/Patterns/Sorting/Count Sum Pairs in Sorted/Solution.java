class Solution {
    int countPairs(int arr[], int target) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int cnt = 0;
        
        for(int i=0; i<arr.length; i++){
            
            if(map.containsKey(target-arr[i])){
                cnt += map.get(target-arr[i]);
            }
            
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        
        return cnt;
    }
}
