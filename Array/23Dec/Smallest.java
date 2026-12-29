import java.util.Scanner;

public class Smallest {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        System.out.print("Enter Size : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.print("Enter Element : ");
       
    
        int sam = arr[0];
        for(int i = 1; i<n; i++){
            if(arr[i] < sam){
                sam = arr[i];
            }
          
        }
        System.out.print("sam "+ sam); 
    }
}
