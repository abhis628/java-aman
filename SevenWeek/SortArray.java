package SevenWeek;

import java.util.*;

public class SortArray {
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        ArrayList<Integer> array=new ArrayList<>();
        System.out.print("enter array size:-");
        int s=sc.nextInt();
        int[] arr=new int[s];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
            array.add(arr[i]);
        }
        Collections.sort(array);
        System.out.print("after sorted " + array);
    }
}
