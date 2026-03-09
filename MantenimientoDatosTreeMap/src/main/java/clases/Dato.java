/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package clases;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.TreeMap;

/**
 *
 * @author cpo
 */
public class Dato 
{
 private TreeMap<String,Persona> personas=new TreeMap<>();
 private Scanner in=new Scanner(System.in); 
 
 public void alta() 
 {
  System.out.print("DNI: ");

  String dni = in.nextLine().toUpperCase();

  if(personas.containsKey(dni)) 
  {

  System.out.println("Ya existe una persona con ese DNI");

  return;
  }

 //Pedir edad
 int edad;
 do
 {
  System.out.print("Edad: ");
  try
   {
    edad= in.nextInt();
    break;
   }catch(InputMismatchException e)
    {
     System.out.println("Dato incorrecto");   
     in.nextLine();
    }
   }while(true);
  in.nextLine();
 
  System.out.print("Nombre: ");
  String nombre = in.nextLine();
  
  System.out.print("Email: ");
  String email = in.nextLine();
  

  Persona u=new Persona(dni ,nombre ,edad ,email);
  
  personas.put(dni, u);
 }
 
 public void baja()
{
 System.out.print("DNI: ");

 String dni = in.nextLine();
 
 if(personas.containsKey(dni))
  {
   System.out.println(personas.get(dni).toString());
      
   System.out.println("Está seguro(S/N)? ");
   String resp=in.nextLine();
 
  if((resp.charAt(0)=='S') || (resp.charAt(0)=='s'))
   personas.remove(dni);
  }
 else System.out.println("No existe ese DNI");
 
 }
 
 public void modificar()
 {
  System.out.print("DNI: ");

  String dni = in.nextLine();
 
  if(personas.containsKey(dni))
   {
    System.out.println(personas.get(dni).toString());
    
    System.out.println("Nueva edad : ");
    try
     {
      personas.get(dni).setEdad(in.nextInt());
     }catch(InputMismatchException e)
      {
       System.out.println("Dato inválido");   
       return;
      }
     
     System.out.print("Nuevo nombre : ");
     personas.get(dni).setNombre(in.nextLine());
     in.nextLine();
     
     System.out.print("Nuevo email : ");
     personas.get(dni).setEmail(in.nextLine());
     
     System.out.println("Nuevos datos :  " + personas.get(dni).toString());
    
     
    }
   else System.out.println("No existe ese DNI");
 }
 
 public void consultar()
 {
  System.out.print("DNI: ");

  String dni = in.nextLine();
 
  if(personas.containsKey(dni))
     System.out.println(personas.get(dni).toString());
     
 }
 
 public void listarPorEmailInverso()
 {
  ArrayList<Persona> listaP=new ArrayList<>(personas.values());
  
  //Ordenamos
  //listaP.sort(Comparator.comparing(UsuarioApp::getNick));
  
  //Ordenación directa ignorando mayúsculas y minúsculas
  //listaP.sort(Comparator.comparing(UsuarioApp::getNick,
  //                                 String.CASE_INSENSITIVE_ORDER).reversed());
  
  listaP.sort(Comparator.comparing(Persona::getEmail,String.CASE_INSENSITIVE_ORDER).reversed()); //de la Z a la A
          
  
  for(Persona u:listaP)
   System.out.println(u.toString());
    
 }
 
 public void listarPorEmailDirecto()
 {
  ArrayList<Persona> listaP=new ArrayList<>(personas.values());
  
  //Ordenamos
  //listaP.sort(Comparator.comparing(UsuarioApp::getNick));
  
  //Ordenación directa ignorando mayúsculas y minúsculas
  //listaP.sort(Comparator.comparing(UsuarioApp::getNick,
  //                                 String.CASE_INSENSITIVE_ORDER).reversed());
  
  listaP.sort(Comparator.comparing(Persona::getEmail,String.CASE_INSENSITIVE_ORDER)); //de la A a la Z
          
  
  for(Persona u:listaP)
   System.out.println(u.toString());
    
 }
 
 
 
 
 
}
