class Solution {
    List<List<Integer>> answer = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        dfs(nums, 0, new ArrayList<>());
        return answer;
    }
    private void dfs(int[] nums, int index, List<Integer> subans){
        if(index >= nums.length){
            answer.add(new ArrayList<>(subans));
            return;
        }
        subans.add(nums[index]);
        dfs(nums, index+1, subans);
        subans.remove(subans.size() - 1);
        dfs(nums, index+1, subans);
    }
}
