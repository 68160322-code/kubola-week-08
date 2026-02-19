public class lab8_2_2 {
    public static void main (String[] args) {
        student s1;
        student s2;

        s1 = new student() ;
        s2 = new student() ;

        s1.readData();
        s2.readData();

        s1.fintotal();
        s2.fintotal();

        s1.computegrade();
        s2.computegrade();

        s1.showreport();
        s2.showreport();

    }

}
