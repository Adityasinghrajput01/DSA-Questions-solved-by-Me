class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        boolean visited[] =  new boolean[nums.length];
        backtrack(nums,new ArrayList<>(),list,visited);
        return list;
    }
    public void backtrack(int nums[] ,List<Integer> temp , List<List<Integer>>list,boolean visited[]){
        if(nums.length==temp.size()){
            list.add(new ArrayList<>(temp));
        }
        for(int i = 0;i<nums.length;i++){
            if(visited[i]) continue;
            temp.add(nums[i]);
            visited[i] = true;
            backtrack(nums,temp,list,visited);
            temp.remove(temp.size()-1);
            visited[i] = false;
    }
}
}