class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        
        ArrayList<Integer> ans = new ArrayList<>();
        for(int i=0;i<bulbs.size();i++){
            int c=0;
            for(int j=0;j<bulbs.size();j++){
               if(bulbs.get(i)==bulbs.get(j)){
                c++;
               }
            }
            if(c%2!=0){
                ans.add(bulbs.get(i));
                bulbs.set(i,0);
              
            }
        }
        Collections.sort(ans);
        return ans;

    }
}