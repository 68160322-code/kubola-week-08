import java.util.Scanner;


class student {
    int id ;
    String name ;
    String last ;
    int hw ;
    int mid ;
    int fin ;
    int total ;
    char grade ;
    public void readData() {
        Scanner sc = new Scanner(System.in);


        System.out.println("this program compute grade");
        System.out.println("Enter student id :");
        id = sc.nextInt();
        System.out.println("Enter firstname :");
        name = sc.nextLine();
        System.out.println("Enter lastname :");
        last = sc.nextLine();
        System.out.println("Enter midterm :");
        mid = sc.nextInt();
        System.out.println("Enter finalterm :");
        fin = sc.nextInt();
        System.out.println("Enter homework :");
        hw  = sc.nextInt();
    }
    public void fintotal() {
        total = hw + mid + fin ;
    }
    public void computegrade() {
        if(total >=80){
            grade = 'A';
        } else if(total >=70){
            grade = 'B';
        } else if (total >=60) {
            grade = 'C';
        } else if (total >=50) {
            grade = 'D';
        } else grade = 'F';


    }


    public void showreport() {
        System.out.println("----------Grade report----------");
        System.out.println("ID: "+id);
        System.out.println("Name: "+name+"  "+last);
        System.out.println("Midterm: "+mid);
        System.out.println("Homework: "+hw);
        System.out.println("Finalterm: "+fin);
        System.out.println("Total: "+total);
        System.out.println("Grade: "+grade);


    }




}





