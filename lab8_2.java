import java.util.Scanner;

public class lab8_2 {
     public static void main (String[] args) {
         Scanner sc = new Scanner(System.in);


         int id ;
         String name ;
         String last ;
         int hw ;
         int mid ;
         int fin ;
         int total ;
         char grade ;


         System.out.println("this program compute grade");
         System.out.print("Enter student id :");
         id = sc.nextInt();
         System.out.print("Enter firstname :");
         name = sc.nextLine();
         System.out.print("Enter lastname :");
         last = sc.nextLine();
         System.out.print("Enter midterm :");
         mid = sc.nextInt();
         System.out.print("Enter finalterm :");
         fin = sc.nextInt();
         System.out.print("Enter homework :");
         hw  = sc.nextInt();


         total = hw + mid + fin ;


         if(total >=80){
             grade = 'A';
         } else if(total >=70){
             grade = 'B';
         } else if (total >=60) {
             grade = 'C';
         } else if (total >=50) {
             grade = 'D';
         } else grade = 'F';

         int id2 ;
         String name2 ;
         String last2 ;
         int hw2 ;
         int mid2 ;
         int fin2 ;
         int total2 ;
         char grade2 ;


         System.out.println("this program compute grade");
         System.out.print("Enter student id :");
         id2 = sc.nextInt();
         System.out.print("Enter firstname :");
         name2 = sc.nextLine();
         System.out.print("Enter lastname :");
         last2 = sc.nextLine();
         System.out.print("Enter midterm :");
         mid2 = sc.nextInt();
         System.out.print("Enter finalterm :");
         fin2 = sc.nextInt();
         System.out.print("Enter homework :");
         hw2  = sc.nextInt();


         total2 = hw2 + mid2 + fin2 ;


         if(total >=80){
             grade2 = 'A';
         } else if(total2 >=70){
             grade2 = 'B';
         } else if (total2 >=60) {
             grade2 = 'C';
         } else if (total2 >=50) {
             grade2 = 'D';
         } else grade2 = 'F';

         System.out.println("----------Grade report----------");
         System.out.println("ID: "+id);
         System.out.println("Name: "+name+"  "+last);
         System.out.println("Midterm: "+mid);
         System.out.println("Homework: "+hw);
         System.out.println("Finalterm: "+fin);
         System.out.println("Total: "+total);
         System.out.println("Grade: "+grade);


         System.out.println("----------Grade report----------");
         System.out.println("ID: "+id2);
         System.out.println("Name: "+name2+"  "+last2);
         System.out.println("Midterm: "+mid2);
         System.out.println("Homework: "+hw2);
         System.out.println("Finalterm: "+fin2);
         System.out.println("Total: "+total2);
         System.out.println("Grade: "+grade2);


     }


}
