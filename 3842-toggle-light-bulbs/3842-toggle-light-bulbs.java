class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
       
          ArrayList<Integer> List = new ArrayList<>();
        for(int x : bulbs){
            if(List.contains(x)) List.remove(Integer.valueOf(x)) ;
            else List.add(x);
        }Collections.sort(List);
        return List;
      
        }

    }
