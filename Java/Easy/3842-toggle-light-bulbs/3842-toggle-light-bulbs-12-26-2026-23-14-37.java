import java.util.*;
class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
          List<Integer> list=new ArrayList<>();
            for(int num : bulbs){
                if(list.contains(num)){
                    list.remove(Integer.valueOf(num)); 
                }else {
                    list.add(num);
                     
                }
       }
     Collections.sort(list);
       return new ArrayList<>(list);
    }
}