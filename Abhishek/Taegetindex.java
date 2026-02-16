package Abhishek;

import java.util.*;

 class Targetindex {
    public List<Integer>  targetindex(int[] nums,int target){
        List<Integer> result=new ArrayList<>();
        Arrays.sort(nums);
        int sp=0,ep=nums.length;
        while(sp<=ep){
            int mid=sp+(ep-sp)/2;
            if(nums[mid]==target){
                int i=mid;
                while(i>=0&&nums[i]==target)
                    i--;
                    i++;
                 while(i< nums.length&&nums[i]==target){
                     result.add(i);
                     i++;
                 }
                 return result;
            }else if(nums[mid]<target){
                sp=mid+1;
            }else{
                ep=mid-1;
            }
        }
        return result;
    }
    public static void main(String[] as){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter size:-");
        int s=sc.nextInt();
        Targetindex obj=new Targetindex();
        int[] arr=new int[s];
        System.out.print("enter element:-");
        for(int i=0;i<s;i++){
            arr[i]=sc.nextInt();
        }
        System.out.print("enter target:-");
        int target=sc.nextInt();
        List<Integer> output=obj.targetindex(arr,target);
        System.out.print("target index:-" + output);

    }
}
