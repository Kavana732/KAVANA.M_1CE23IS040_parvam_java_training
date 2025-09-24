package day3;
import java.util.HashMap;
import java.util.Map;
public class hashmap1 {

    public static void main(String args[]){
        Map<String,Integer> fruits=new HashMap<>();
        fruits.put("Mango",100);
        fruits.put("Apple",200);
        fruits.put("orange",400);
        for(Map.Entry<String,Integer>entry:fruits.entrySet()){
            System.out.println("getKey:"+entry.getKey()+",getValue:"+entry.getValue());
        }
    }
    
}
