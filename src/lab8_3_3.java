public class lab8_3_3 {


    public static void main(String[] args) {

        Student[] students = new Student[10];


        for (int i = 0; i < students.length; i++) {
            System.out.println("\n===== Student " + (i + 1) + " =====");
            students[i] = new Student();
            students[i].readData();
            students[i].findTotal();
            students[i].computeGrade();
        }


        System.out.println("\n\n========== ALL STUDENTS REPORT ==========");
        for (int i = 0; i < students.length; i++) {
            students[i].showReport();
        }
    }
}