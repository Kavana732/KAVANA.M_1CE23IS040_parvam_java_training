package day3;
import java.util.ArrayList;
public class Arraylistexample {
    public static void main(String[]args){
        ArrayList<String> fruits=new ArrayList<>();
        fruits.add("Apple");
        fruits.add("banana");
        fruits.add("grapes");
        fruits.add("orange");
        fruits.remove("banana");
        for(String fruit:fruits){
            System.out.println(fruit);
        }

    }

    
}
