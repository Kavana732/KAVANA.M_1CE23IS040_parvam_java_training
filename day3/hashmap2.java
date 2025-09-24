package day3;
import java.util.HashMap;
import java.util.Map;


public class hashmap2 {
    public static void main(String args[]){
        Map<Integer,String> student=new HashMap<>();
            student.put(1,"kavana");
            student.put(2,"kavya");
            student.put(3,"keerthi");
            for(Map.Entry<Integer,String>entry:student.entrySet()){
                System.out.println("getKey:"+entry.getKey()+",getValue:"+entry.getValue());
            }


        }
    }
