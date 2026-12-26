public class ToggleLightBulbs {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();


        Map<Integer,Boolean> map = new TreeMap<>();

        for(int i=0;i<bulbs.size();i++){
            int bulb = bulbs.get(i);
            map.put(bulb, !map.getOrDefault(bulb, false));

        }
        for(Map.Entry<Integer, Boolean> entry : map.entrySet()) {
            if(entry.getValue()){
                ans.add(entry.getKey());
            }


        
    }
    return ans;
    }
}
