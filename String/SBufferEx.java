package String;

public class SBufferEx {
    public static void main(String[] as){
        StringBuffer name2=new StringBuffer("java");
//        name2.append("aman");
//        System.out.println(name2);
//        name2.reverse();
//        System.out.println(name2);
//        name2.insert(2,"");
//        System.out.println(name2);
//        name2.replace(0,9,"java aman");
//        System.out.println(name2);
//        System.out.println(name2.capacity());
//        char ch=name2.charAt(2);
//        System.out.println(ch);
        name2.setCharAt(2,'x');
        System.out.print(name2);
        name2.toString();
        System.out.print(name2);

    }
}
