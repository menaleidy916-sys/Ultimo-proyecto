/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ultimaclase;

import java.util.Scanner;

/**
 *
 * @author B17-1-0207-012
 */
public class Ultimaclase {
public static void main (String[] args){

    double nota;
    
    System.out.println("ingrese la nota santiago ");
    
    Scanner capturanota = new Scanner(System.in);
    nota = capturanota.nextDouble();
    
    System.out.println("la nota de santiago fue;" + nota );

        if (nota > 3.0) {
            System.out.println("¡Aprobó la materia! ");
        } else if (nota == 3.0) {
            System.out.println("Pasa");
        } else {
            System.out.println("Reprobó la materia ");
        }


    
    int opcion;
        System.out.println("Seleccione su estado civil:");
        System.out.println("1. Valor no especificado");
        System.out.println("2. Casado");
        System.out.println("3. Separado");
        System.out.println("4. Viudo");
        System.out.println("5. Divorciado");
        System.out.print("Ingrese una opción (1-5): ");
    
        Scanner capturaestado = new Scanner(System.in);
        opcion = capturaestado.nextInt();
        
        String estadocivil = "";
        
        switch (opcion)
        {
            case 1:
            estadocivil = "valor no especificado";
            break;
            
            case 2:
                estadocivil = "Casado";
                break;
                
            case 3:
                estadocivil = "Separado";
                break;
                
            case 4:
                estadocivil = "Viudo";
                break;
                
            case 5:
                estadocivil = "Divorciado";
                break;
            default:
                estadocivil =" elija una opcion que este entre 1, 2, 3, 4, 5 ";
                        
                      
        
        }

  System.out.println("el estado civil de santiago es " + estadocivil);
  
  
  
  int suma =0;
  int i=0;
  while (suma<=100)
  {
      i++;
      suma=suma+1;
  

  
  }
System.out.println("la suma de i=1,"+i+" es "+suma);

  //aja
  
  }
}
