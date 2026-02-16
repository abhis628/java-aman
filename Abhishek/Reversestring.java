package Abhishek;

public class Reversestring {
    public static void main(String[] as){
        String str="Abhishek";
        char[] ch=str.toCharArray();
        System.out.print("reversed array:-");
        for(int i=ch.length-1;i>=0;i--){
            System.out.print(ch[i]);
        }
    }
}
