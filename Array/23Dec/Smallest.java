import java.util.Scanner;

public class Smallest {
    public static void main(String[] args) {
  
       
        for(int i = 0; i<n; i++){
         arr[i] = sc.nextInt();
        }  
        int sam = arr[0];
        for(int i = 1; i<n; i++){
            if(arr[i] < sam){
                sam = arr[i];
            }
          
        }
        System.out.print("sam "+ sam); 
    }
}
