import java.util.*;

public class hashmap {
    public static void main(String[] args) {
      HashMap<Integer,Integer> map = new HashMap<>();
      map.put(10,100);
      map.put(11,1000);
      map.put(12,200);
      map.put(13,300);
      map.put(10,1000);
      System.out.println(map);
      
      HashMap<String,Integer> country = new HashMap<>();
      country.put("India",100);
      country.put("China",1000);
      country.put("USA",200);
      country.put("Sri Lanka",300);
      System.out.println(country.get("Sri Lanka"));
      System.out.println(country);
      System.out.println(country.containsKey("India"));
      System.out.println(country.isEmpty());
      country.remove("China");
      System.out.println(country);
      for(HashMap.Entry<String,Integer> entry:country.entrySet()){
          System.out.println(entry.getKey()+" ---> "+entry.getValue());
      }
    }
}