import java.util.*;
//You are given a constant array A.
//You are required to return another array which is the reversed form of the input array.

public class Main{

    static Scanner sc=new Scanner(System.in);

    public int[] dynamicInput1DReader(){
        //Array 1-d input
        System.out.print("Enter the size of the array: ");
        int n=sc.nextInt();

        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }

        return arr;
    }

    public int[] solution(int arr[]){
        int n=arr.length;
        int rev[]=new int[n];
        int i=0;
        while(n>0){
            rev[i]=arr[n-1];
            i++;
            n--;
        }
        return rev;
    }

    public void print1DArray(int arr[], int n){
        System.out.print("Output: ");
        for(int i=0;i<n;i++){
            System.out.print(arr[i] +" ");
        }
        System.out.println();
    }

    public static void main(String[] args){
        Main obj=new Main();
        int arr[]= obj.dynamicInput1DReader();
        int rev[]=obj.solution(arr);
        obj.print1DArray(rev, rev.length);
    }
}