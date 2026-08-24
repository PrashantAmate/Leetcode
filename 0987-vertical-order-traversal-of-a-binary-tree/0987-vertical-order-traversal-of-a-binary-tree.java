class Solution {
       TreeMap<Integer , TreeMap<Integer, ArrayList<Integer>>> map = new TreeMap<>();
    public List<List<Integer>> verticalTraversal(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        if(root == null) return res;
         
         dfs(root,0 , 0);
         
        for (Map.Entry< Integer, TreeMap<Integer,ArrayList<Integer>>> entry : map.entrySet()) {
            TreeMap<Integer, ArrayList<Integer>> levelMap = entry.getValue();
            ArrayList<Integer>list = new ArrayList<>();

            for (Map.Entry<Integer,ArrayList<Integer>> subEntry : levelMap.entrySet()) {
                ArrayList<Integer> sublist= subEntry.getValue();
                Collections.sort(sublist);  
                list.addAll( sublist);
            }
    res.add(list);
    }
    return res;
    }

    private void dfs(TreeNode root , int col ,int level ){
        if(root== null ) return;
        
         map.putIfAbsent(col,new TreeMap<>());
        map.get(col).putIfAbsent(level , new ArrayList<>());

        map.get(col).get(level).add(root.val);
        dfs(root.left , col - 1,  level +1);
        dfs(root.right , col +1 , level +1);

    }
}