import java.util.Scanner;
public class ReverseArray{

public static void main(String args[]){
    Scanner scn = new Scanner(System.in);
    System.out.println("Enter the size of the array: ");

    int n = scn.nextInt();
    int arr[] = new int[n];

    System.out.println("Enter the elements in the array: ");
    for(int i=0; i<n;i++){
        arr[i] = scn.nextInt();
    }

    System.out.println("Reverse array:");
    for(int i=arr.length-1;i>=0;i--){
        System.out.print(arr[i]+" ");
    }
}
}
