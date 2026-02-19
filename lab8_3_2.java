public class lab8_3_2 {
    public static void main (String[] args){
            student s[] ;

            s= new student[10];

            for(int i = 0;i<10;i++){
                s[i]= new student();
                s[i].readData();
                s[i].fintotal();
                s[i].computegrade();

            }
            for(int i = 0;i<10;i++)
                s[i].showreport();

    }
}
