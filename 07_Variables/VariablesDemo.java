class VariablesDemo {
    static String institute = "AIUB"; // static variable
    String studentName; // instance variable

    VariablesDemo(String studentName) {
        this.studentName = studentName;
    }

    void showDetails() {
        int semester = 7; // local variable
        System.out.println("Student   : " + studentName);
        System.out.println("Institute : " + institute);
        System.out.println("Semester  : " + semester);
    }

    public static void main(String[] args) {
        VariablesDemo student1 = new VariablesDemo("Anik");
        VariablesDemo student2 = new VariablesDemo("Maruf");

        student1.showDetails();
        System.out.println();
        student2.showDetails();
    }
}
