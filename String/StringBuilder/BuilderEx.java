package String.StringBuilder;

public class BuilderEx {


    public static void main(String[] as){

        StringBuilder sc=new StringBuilder("bipin");

        sc.append(" aditya");
        System.out.println(sc);
        sc.insert(2,'P');
        System.out.println(sc);
        sc.replace(0,6,"BIPIN");
        System.out.println(sc);
//        sc.delete(0,3);
//        sc.reverse();
        sc.toString();
        System.out.println(sc);
    }
}
