public class Student {
    int studentRollNumber;
    String studentName;
    String studentAddress;
    String studentFaculty;
    public void displayInfo(){
        System.out.println("Name: "+studentName);
        System.out.println("Roll Number: "+studentRollNumber);
        System.out.println("Address: "+studentAddress);
        System.out.println("Faculty: "+studentFaculty);
    }
    public void calculateGrade(int marks){
        if(marks>=90){
            System.out.println("Grade: A");
        }else if(marks>=80){
            System.out.println("Grade: B");
        }else if(marks>=70){
            System.out.println("Grade: C");
        }else if(marks>=60){
            System.out.println("Grade: D");
        }else{
            System.out.println("Grade: F");
        }
    }
    public void viewStudentProgress(int marks){
        displayInfo();
        calculateGrade(marks);
    }
}

