/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.experimentsleaning;

/**
 *
 * @author user3
 */


import java.util.Scanner;
import java.util.ArrayList;

class Abg {
    
    String abe, frd, dhr, wex, frdq, wfrd;
    int sx;
    Abg(String abe, String frd, String wex, int sx, String frdq, String wfrd){this.abe=abe; this.dhr = dhr;this.frd=frd;this.wfrd =wfrd;this.wex=wex; this.sx=sx; this.frdq=frdq;}



    
    
    ArrayList<Abg> Toiopl =new ArrayList();
    
    Scanner abd = new Scanner (System.in);
    
  void made(){
      String uiop;
      System.out.println("///////////////////////////////////////////////////////////");
      System.out.println("*********************************************************");
      System.out.println("\n\t\tBRING IT ON!!!\n");
      System.out.println("*********************************************************");
      System.out.println("///////////////////////////////////////////////////////////");
      
      System.out.println("Enter (1) to procide or any other key to exit");
            uiop = abd.nextLine();
      System.out.println("*********************************************************");
      System.out.println("///////////////////////////////////////////////////////j////");
      
      while(true){
     if(uiop.equals("1")){uio();break;}

     else{System.out.println("\t\tGood Bye");
      System.out.println("///////////////////////////////////////////////////////////");
      System.out.println("*********************************************************");
      System.out.println("///////////////////////////////////////////////////////////");
      break;}
      }  abd.close();   
      }
                 
   
  void uio(){
      String duy;
      String dly;
     
  while(true){
      
      
      System.out.println("\n\t What would you like to do?\n");
      System.out.println("///////////////////////////////////////////////////////////");
      System.out.println("*********************************************************");
      System.out.println("\n(1) Give your info.");
      System.out.println("(2) Search for your info.");
      System.out.println("(3) Update info.");
      System.out.println("(4) Delete info.");
      System.out.println("(5) See all info.");
      System.out.println("(6) Exit.\n");
  
      System.out.println("///////////////////////////////////////////////////////////");
      System.out.println("///////////////////////////////////////////////////////////");
      
      System.out.print("Enter your your choice: ");
      duy = abd.nextLine();
      switch(duy){
          case "1" -> { // it was like this case "1" :; now it like this it call it convet to switch rule. noticed it didn't need break;
              ioj();
              System.out.println("Enter (1) to WWYL or any other key to Exit.");
              dly=abd.nextLine();
                  if (dly.equals("1")) {
                      continue;
                  } else {
                      System.out.println("\tGoodBye.");
                  }
              }
          
          case "2" -> {
              ghjd();
              System.out.println("Enter (1) to WWYL or any other key to Exit.");
              dly=abd.nextLine();
                  if (dly.equals("1")) {
                      continue;
                  } else {
                      System.out.println("\tGoodBye.");
                  }
              }
                              
          case "3" -> {
              hjef();
              System.out.println("Enter (1) to WWYL or any other key to Exit.");
              dly=abd.nextLine();
                  if (dly.equals("1")) {
                      continue;
                  } else {
                      System.out.println("\tGoodBye.");
                  }
              }
                              
          case "4" -> {
              System.out.println("Enter (1) to WWYL or any other key to Exit.");
              dly=abd.nextLine();
                  if (dly.equals("1")) {
                      continue;
                  } else {
                      System.out.println("\tGoodBye.");
                  }
              }
                              
          case "5" -> {
              System.out.println("Enter (1) to WWYL or any other key to Exit.");
              dly=abd.nextLine();
                  if (dly.equals("1")) {
                      continue;
                  } else {
                      System.out.println("\tGoodBye.");
                  }
              }
                              
          case "6" -> System.out.println("\tGoodBye.");
          
          default -> {
              System.out.println("Enter from the given options\n");
              System.out.println("///////////////////////////////////////////////////////////");
              System.out.println("///////////////////////////////////////////////////////////");
              continue;
              }
          
      
      }
break;
      
  }
  }
          
     
   public void ioj(){
      
       while(true){
           
       System.out.println("*********************************************************");
       System.out.println("///////////////////////////////////////////////////////////");
       System.out.println("\n\tPLEASE ENTER YOUR INFO.\n");
       System.out.println("///////////////////////////////////////////////////////////");
       System.out.println("*********************************************************");
         
       System.out.print("\nEnter your name: ");
          abe = abd.nextLine();
       System.out.print("Enter your code: ");
          frd= abd.nextLine();
       System.out.print("Enter your school: ");
          wex= abd.nextLine();
       System.out.print("Enter your grade: ");
          sx= abd.nextInt();
          abd.nextLine();
       System.out.print("Enter your errors: ");
          frdq = abd.nextLine();
       System.out.print("Enter your UOP: ");
          wfrd= abd.nextLine();
          
      
      System.out.println("\n///////////////////////////////////////////////////////////");
      System.out.println("*********************************************************");
          
               System.out.println("Product details have been successfully saved.");
               Toiopl.add(new Abg(abe,frd,wex,sx,frdq,wfrd)); 
               
               System.out.println("\n\tAdd another info?: \n(y) yes, enter any other key to exit back to info.");
               String bn= abd.nextLine();
               
               if(bn.equalsIgnoreCase("y")||bn.equalsIgnoreCase("yes")){
                        continue;}
               else{break;}
   }
   }
   
   void ghjd(){
       
      System.out.println("*********************************************************");
      System.out.println("\n///////////////////////////////////////////////////////////");
      System.out.println("\n\tSEARCH FOR YOUR INFO!!!");
      System.out.println("\n///////////////////////////////////////////////////////////");
      System.out.println("*********************************************************");
       
       System.out.print("Enter your name: ");
       abe = abd.nextLine();
       
       
       for(int g = 0;g <Toiopl.size();g++ ){
       if(abe.equals(Toiopl.get(g).abe)){
           System.out.println("///////////////////////////////////////////////////////////");
           System.out.println("*********************************************************");
           System.out.println("*********************************************************");
       

           
           System.out.println("\nFound: \t"+Toiopl.get(g).abe);
           System.out.println("\n*********************************************************");
           System.out.println("///////////////////////////////////////////////////////////\n");
           System.out.println("YOUR NAME: \t"+Toiopl.get(g).abe);
           System.out.println("YOUR CODE: \t"+Toiopl.get(g).frd);
           System.out.println("YOUR SCHOOL: \t"+Toiopl.get(g).wex);
           System.out.println("YOUR GRADE: \t"+Toiopl.get(g).sx);
           System.out.println("YOUR ERROR: \t"+Toiopl.get(g).frdq);
           System.out.println("YOUR UOP: \t"+Toiopl.get(g).wfrd);
           System.out.println("\n*********************************************************");
           System.out.println("///////////////////////////////////////////////////////////");
           System.out.println("///////////////////////////////////////////////////////////");
           System.out.println("///////////////////////////////////////////////////////////");
       
       
           
       break;}
       if(g==Toiopl.size()-1){
           System.out.println("///////////////////////////////////////////////////////////");
           System.out.println("///////////////////////////////////////////////////////////");
           System.out.println("///////////////////////////////////////////////////////////\n");
           System.out.println("Not not found!!!");
           System.out.println("\n*********************************************************");
           System.out.println("///////////////////////////////////////////////////////////");
           System.out.println("///////////////////////////////////////////////////////////");break;}
       }
   }
   
   void hjef(){
      System.out.println("*********************************************************");
      System.out.println("\n///////////////////////////////////////////////////////////");
      System.out.println("\n\tUPDATE YOUR INFO!!!");
      System.out.println("\n///////////////////////////////////////////////////////////");
      System.out.println("*********************************************************");
       String fj;
       System.out.print("Enter your name: ");
       abe = abd.nextLine();
       
        for (int l = 0; l<Toiopl.size();l++) {
            if(abe.equals(Toiopl.get(l).abe)){
                System.out.println("*********************************************************");
                System.out.println("\n///////////////////////////////////////////////////////////");
                System.out.println("Found Your Info.");
                System.out.println("YOUR NAME: \t"+Toiopl.get(l).abe);
                System.out.println("YOUR CODE: \t"+Toiopl.get(l).frd);
                System.out.println("YOUR SCHOOL: \t"+Toiopl.get(l).wex);
                System.out.println("YOUR GRADE: \t"+Toiopl.get(l).sx);
                System.out.println("YOUR ERROR: \t"+Toiopl.get(l).frdq);
                System.out.println("YOUR UOP: \t"+Toiopl.get(l).wfrd);
                System.out.println("///////////////////////////////////////////////////////////");
                System.out.println("\n*********************************************************");
                System.out.println("///////////////////////////////////////////////////////////");
                System.out.println("///////////////////////////////////////////////////////////");
                System.out.println("\n\tWHAT WOULD YOU LIKE TO UPDATE IN IT?\n");
                System.out.println("///////////////////////////////////////////////////////////\n");
                System.out.println("\tName, Code, School,Grade, Error,Uop");
                String gh = abd.nextLine();
                System.out.println("\n///////////////////////////////////////////////////////////");
                if(gh.equalsIgnoreCase("name")){
                     System.out.print("Update "+Toiopl.get(l).abe+" to: ");
                     fj = abd.nextLine();
                     Toiopl.get(l).abe = fj;
                     
                     System.out.println("");
                     System.out.println("");}
                
                else if(gh.equalsIgnoreCase("Code")){
                     System.out.print("Update "+Toiopl.get(l).frd+" to: ");
                      fj = abd.nextLine();
                       Toiopl.get(l).frd = fj;
                     System.out.println("");
                     System.out.println("");}
                
                 else if(gh.equalsIgnoreCase("School")){
                     System.out.print("Update "+Toiopl.get(l).wex+" to: ");
                      fj = abd.nextLine();
                      Toiopl.get(l).wex = fj;
                      
                     System.out.println("");
                      System.out.println("");}
                 
                 else if(gh.equalsIgnoreCase("Grade")){
                     System.out.print("Update "+Toiopl.get(l).sx+" to: ");
                     int fij = abd.nextInt();
                             abd.nextLine();
                      Toiopl.get(l).sx = fij;
                     System.out.println("");
                      System.out.println("");}
                 
                 else if(gh.equalsIgnoreCase("Error")){
                     System.out.print("Update "+Toiopl.get(l).frdq+" to: ");
                      fj = abd.nextLine();
                       Toiopl.get(l).frdq = fj;
                     System.out.println("");
                      System.out.println("");}
                 
                 else if(gh.equalsIgnoreCase("Uop")){
                     System.out.print("Update "+Toiopl.get(l).wfrd+" to: ");
                      fj = abd.nextLine();
                       Toiopl.get(l).wfrd = fj;
                      System.out.println("");
                      System.out.println("");}
                 else {
                     
                     System.out.println("\n///////////////////////////////////////////////////////////");
                     System.out.println("PLEASE ENTER THE CORRECT OPTIONS!!!");
                     System.out.println("\n///////////////////////////////////////////////////////////");
                 
                 }

             //   System.out.println("");


            }
        }
   
   }
   
}

      
      
