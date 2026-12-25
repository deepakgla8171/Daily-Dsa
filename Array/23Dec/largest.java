import java.util.Scanner;

public class largest {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
        System.out.print("Enter Size : ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.print("Enter Element : ");
       
        for(int i = 0; i<n; i++){
         arr[i] = sc.nextInt();
        }  
        int lar = arr[0];
        for(int i = 1; i<n; i++){
            if(arr[i] > lar){
                lar = arr[i];
            }
          
        }
        System.out.print("lar "+ lar);
     
        
    }
}
