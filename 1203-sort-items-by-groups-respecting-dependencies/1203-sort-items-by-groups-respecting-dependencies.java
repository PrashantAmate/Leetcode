class Solution {
    private List<Integer> topologicalSort(
        List<List<Integer>> graph,
        int[] inDegree
    ) {
        int nodeCount = graph.size();

        Queue<Integer> queue = new ArrayDeque<>();
        List<Integer> order = new ArrayList<>(nodeCount);

        for (int node = 0; node < nodeCount; node++) {
            if (inDegree[node] == 0) {
                queue.offer(node);
            }
        }

        while (!queue.isEmpty()) {
            int current = queue.poll();
            order.add(current);

            for (int neighbor : graph.get(current)) {
                inDegree[neighbor]--;

                if (inDegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        if(order.size() !=nodeCount){
            return Collections.emptyList();
        }

        return order;
    }
    public int[] sortItems(
        int n,
        int m,
        int[] group,
        List<List<Integer>> beforeItems
    ) {
        int groupc = m;
        for(int item = 0;item< n;item++) {
            if(group[item] == -1){
                group[item] = groupc;
                groupc++;
            }
        }
        List<List<Integer>> itemGraph = new ArrayList<>(n);
        List<List<Integer>> groupGraph =
            new ArrayList<>(groupc);
        int[] itemInDegree = new int[n];
        int[] groupInDegree = new int[groupc];

        for(int item = 0;item<n;item++){
            itemGraph.add(new ArrayList<>());
        }

        for(int currg = 0; currg <groupc;currg++){
            groupGraph.add(new ArrayList<>());
        }
        for(int item = 0; item <n;item++){
            int toGroup = group[item];

            for(int pItem : beforeItems.get(item)){
                
                itemGraph.get(pItem).add(item);
                itemInDegree[item]++;
                int fromG = group[pItem];
                if (fromG != toGroup) {
                    groupGraph.get(fromG).add(toGroup);
                    groupInDegree[toGroup]++;
                }
            }
        }
        List<Integer> groupOrder =
            topologicalSort(groupGraph, groupInDegree);

        List<Integer> itemOrder =
            topologicalSort(itemGraph, itemInDegree);

        if(groupOrder.isEmpty() || itemOrder.isEmpty()) {
            return new int[0];
        }
        List<List<Integer>> groupedItems = new ArrayList<>(groupc);

        for(int currg = 0; currg < groupc; currg++){
            groupedItems.add(new ArrayList<>());
        }

        for(int item : itemOrder){
            groupedItems.get(group[item]).add(item);
        }
        int[] answer = new int[n];
        int position = 0;

        for(int currg : groupOrder) {
            for(int item : groupedItems.get(currg)) {
                answer[position] = item;
                position++;
            }
        } return answer;
    }
}