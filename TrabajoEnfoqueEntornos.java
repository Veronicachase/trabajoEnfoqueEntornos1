
package trabajo;

import java.util.Arrays;
import java.util.Scanner;


public class Trabajo{

    public static void main(String[] args) {
     
        int [] numeros = new int [10];
       
        Scanner sc = new Scanner(System.in);
        
       for(int i = 0; i < numeros.length; i++){
       System.out.println("Escriba el núemero correspondiente a la posición " + i );
       numeros[i]=sc.nextInt();  
          
       } 
       
        System.out.println("Mostrando todos los número " + Arrays.toString(numeros));
        
      for(int j = 0; j < numeros.length; j++){
           
           
       if(numeros[j] % 2 ==0){
           System.out.println(" el numero " + numeros[j]+ " es par" );
          
       
      } else{
           System.out.println(" el numero " + numeros[j] + " es impar" );
          
       }
           
       }
            Arrays.sort(numeros);
           System.out.println("Numeros ordenados " + Arrays.toString(numeros)); 
       }
       
      }    
    
    

