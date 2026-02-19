import java.util.Scanner;

public class lab8_3 {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);


        int id;
        String name;
        String last;
        int hw;
        int mid;
        int fin;
        int total;
        char grade;

        for(int i =1;i<=10;i++) {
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
            hw = sc.nextInt();


            total = hw + mid + fin;


            if (total >= 80) {
                grade = 'A';
            } else if (total >= 70) {
                grade = 'B';
            } else if (total >= 60) {
                grade = 'C';
            } else if (total >= 50) {
                grade = 'D';
            } else grade = 'F';


            System.out.println("----------Grade report----------");
            System.out.println("ID"+i+": " + id);
            System.out.println("Name: " + name + "  " + last);
            System.out.println("Midterm: " + mid);
            System.out.println("Homework: " + hw);
            System.out.println("Finalterm: " + fin);
            System.out.println("Total: " + total);
            System.out.println("Grade: " + grade);

        }
        }
    }
