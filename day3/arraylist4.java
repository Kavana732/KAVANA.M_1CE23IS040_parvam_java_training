package day3;
import java.util.ArrayList;
public class arraylist4 {
    public static void main(String args[]){
        ArrayList<Integer> numbers=new ArrayList<>();
        numbers.add(25);
        numbers.add(13);
        numbers.add(18);
        numbers.add(7);
        numbers.add(100);
        int max1=java.util.Collections.max(numbers);//maximum number
        System.out.println(max1);
        for(int num:numbers){
            System.out.println(num);
        }

    }
    
}
