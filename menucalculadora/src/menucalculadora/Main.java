/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package menucalculadora;

/**
 *
 * @author PC
 */
      import java.util.Scanner;
      public class Main {
      public static void main (String[]args){
      Scanner input= new Scanner(System.in);
      
      int opcion=0;
      while (opcion !=7){
      
      System.out.println("\nMenú de operaciones");
      System.out.println("1. suma");
      System.out.println("2. resta");
      System.out.println("3. multiplicacion");
      System.out.println("4. divicion");
      System.out.println("5. potencia");
      System.out.println("6. raiz caudrada");
      System.out.println("7. salir");
      System.out.print("elige un opcion(1-7):");
       opcion  = input.nextInt();
     
      
      if (opcion<1||opcion > 7){
      System.out.println("opcion no valida,elige del 1 al 7: ");      
      continue;
      }
      if (opcion == 7) {
    System.out.println("Saliendo del programa, hasta luego!!");
    break;
      }
      System.out.print("ingrese el valor a:");
              double a =input.nextDouble();
              
              double b=0;
              if (opcion !=6){
      System.out.print("Ingrese el valor b:");
      b =input.nextDouble();
              }
               double resultado;
               
     switch (opcion){  
         case 1:
         resultado =a+b;
         System.out.println("El resultado es:"+resultado);
         break;    
       
         case 2:
         resultado=a-b;    
         System.out.println("el resultado es:" +resultado);
         break;
      
         case 3:
         resultado=a*b;    
         System.out.println("el resultado es:" +resultado);
         break;
         
         case 4:
             if (b !=0){
         resultado=a/b;    
         System.out.println("el resultado es:" +resultado);
             }
             else{
                 System.out.println("error: no se puede dividir entre 0");
             }
         break;
         
         case 5:
         resultado=Math.pow(a, b);
         System.out.println("el resultado es:"+ resultado);
         break;
         
         case 6:
             if (a<0){
                 System.out.println("no se pude sacar raiz de un numero negativo ");
             }
             else{
                 resultado=Math.sqrt(a);
                 System.out.println("la raiz cuadrada es:"+resultado);
                
             }
              break;
        
               }        
             }
     input.close();
      }
}