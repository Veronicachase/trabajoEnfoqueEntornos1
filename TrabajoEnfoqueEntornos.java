
package trabajoenfoqueentornos;

import java.util.Scanner;


public class TrabajoEnfoqueEntornos {

   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int [] numero = new int [10];
        int par = 0;
        int impar = 0;
        
        for(int i = 0; i < numero.length; i++){
            System.out.println("Escriba diez numeros enteros");
            numero[i]= sc.nextInt();
            if(numero[i]/ 2 == 0){
                par++;
            } else {
                impar ++;
            }
        }
       
    }
    
}
