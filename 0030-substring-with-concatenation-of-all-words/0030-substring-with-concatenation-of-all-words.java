class Solution {
 public List<Integer> findSubstring(String s, String[] l){
    List<Integer> result = new ArrayList<>();

    if(l.length == 0 || l[0].isEmpty()) return result;

    int size = l[0].length();
    int n = s.length();

    if(n < size * l.length) return result;

    Map<String, Integer> hist = new HashMap<>();

    for(String w : l){
        hist.put(w, hist.getOrDefault(w, 0)+1);
    }

    for(int i = 0; i < size; i++){
        Map<String, Integer> currHist = new HashMap<>();
        int left = i, count = 0;

        for(int j = i; j+size <= n; j += size){
            String word = s.substring(j, j+size);

            if(!hist.containsKey(word)){
                currHist.clear();
                count = 0;
                left = j+size;
            }else{
                currHist.put(word, currHist.getOrDefault(word, 0)+1);
                count++;

                while(currHist.get(word) > hist.get(word)){
                    String prev = s.substring(left, left+size);
                    currHist.put(prev, currHist.get(prev)-1);
                    left += size;
                    count--;
                }

                if(count == l.length){
                    result.add(left);

                    String prev = s.substring(left, left+size);
                    currHist.put(prev, currHist.get(prev)-1);
                    left += size;
                    count--;
                }
            }
        }
    }

    return result;
 }
}