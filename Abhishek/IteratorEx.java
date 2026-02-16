package Abhishek;
 import java.util.*;
public class IteratorEx {
    public static void  main(String[] as){
        ArrayList<String> List=new ArrayList<>();

        List.add("abhishek");
        List.add("aditya");
        List.add("bipin");

        Iterator<String> iterator=List.iterator();
        System.out.println("traversing using iterator");
        while(iterator.hasNext()) {
            String language = iterator.next();
            if (language.equals("bipin")) {
                iterator.remove();
            }
        }
        System.out.println(List);
    }
}
