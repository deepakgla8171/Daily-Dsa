package Array;
import java.util.Scanner; 
public class UserInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Size : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.print("Enter Element : ");
       
        for(int i = 0; i<n; i++){
         arr[i] = sc.nextInt();
        }
        for(int i = 0; i<arr.length; i++){
         System.out.print(arr[i] +" ");
        }
       
    }
}
