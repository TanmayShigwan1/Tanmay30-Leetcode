class Solution {
    public List<Integer> majorityElement(int[] nums) {
       HashMap<Integer, Integer> map = new HashMap<>();
         int threshold = nums.length / 3;

        for(int num:nums){
             map.put(num, map.getOrDefault(num, 0) + 1);
      }

        ArrayList<Integer> ans = new ArrayList<>();

        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            if (entry.getValue() > threshold) {
                ans.add(entry.getKey());
            }
        }return ans;
        
    }
}