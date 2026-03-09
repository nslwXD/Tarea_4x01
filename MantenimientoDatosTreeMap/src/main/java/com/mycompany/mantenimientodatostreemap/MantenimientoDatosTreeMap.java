/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mantenimientodatostreemap;

import clases.*;
import java.util.Scanner;

/**
 *
 * @author cpo
 */
public class MantenimientoDatosTreeMap 
{
    public static void main(String[] args) 
    {
     Dato datos=new Dato();
     
     Scanner in=new Scanner(System.in);
     int opc=-1;
     
     
     
     do
     {
       System.out.println("\n==== MENÚ ====");
       System.out.println("1. Alta");
       System.out.println("2. Baja");
       System.out.println("3. Modificar");
       System.out.println("4. Consultar");
       System.out.println("5. Listado ordenado inverso por Email");
       System.out.println("6. Listado ordenado directo por Email");
       System.out.println("0. Salir");
       System.out.print("Opción: ");

       try
       {
        opc = Integer.parseInt(in.nextLine());
        
       }catch(NumberFormatException carlos)
        {
         System.out.println("Opción incorrecta");  
        }
         
         switch(opc) {

          case 1: datos.alta(); break;

          case 2: datos.baja(); break;
          
          case 3: datos.modificar(); break;

          case 4: datos.consultar(); break;
          
          case 5 : datos.listarPorEmailInverso(); break;
          
          case 6 : datos.listarPorEmailDirecto(); break;
          
          
          }
      
       
     }while(opc!=0);
     
        
    
    }
}
