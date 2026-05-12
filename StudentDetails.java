/*
import java.util.ArrayList;
import java.util.Scanner;
*/
/*


class Student{
    private int id;
    private String name;
    private double marks;
    private String grade;

    public Student(int id,String name,double marks){
        this.id=id;
        this.name=name;
        this.marks=marks;
        calculateGrade();
    }

    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public double getMarks(){
        return marks;

    }
    public String getGrade(){
        return grade;
    }

    public void setName(String name){
        this.name=name;
    }
    public void setMarks(double marks){
        this.marks=marks;
        calculateGrade();
    }

    private void calculateGrade(){
        if(marks>=90)  grade="A Grade";
        else if (marks>=80) grade="B Grade";
        else if (marks>=70) grade="C Grade";
        else if (marks>=60) grade="D Grade";
        else grade="Fail";

        }
    public void display(){
        System.out.println("----------Student Details----------");
        System.out.println("Id:     "+id);
        System.out.println("Name:   "+name);
        System.out.println("Marks:  "+marks);
        System.out.println("Grade:  "+grade);
    }


}

class StudentManager{
    private ArrayList<Student> students=new ArrayList<>();

    public void addStudent(Student student){
        students.add(student);
        System.out.println("Student Added Successfully!");
    }

    public void updateStudent(int id,String name,double marks){
        for(Student s: students){
            if (s.getId()==id){
                s.setName(name);
                s.setMarks(marks);

                System.out.println("Student Updated Successfully!");
                return;
            }
        }
        System.out.println("Student Not Found!");
    }

    public void displayAll(){
        for(Student s:students){
            s.display();
        }
    }

    public Student findStudent(int id){
        for(Student s: students){
            if (s.getId()==id) return s;
        }
        return null;
    }
}






public class StudentDetails {
    public static void main(String [] args){

            Scanner sc=new Scanner(System.in);
            StudentManager manager=new StudentManager();

            while(true){

                System.out.println("\n1. Add Student");
                System.out.println("2. Update Student");
                System.out.println("3. Display Student");
                System.out.println("4. Exit");

                int choice=sc.nextInt();

                switch (choice){
                    case 1:
                        System.out.println("Enter id: ");
                        int id=sc.nextInt();
                        sc.nextLine();

                        System.out.println("Enter name: ");
                        String name=sc.nextLine();

                        System.out.println("Enter Marks: ");
                        double marks=sc.nextDouble();

                        manager.addStudent(new Student(id,name,marks));
                        break;

                    case 2:
                        System.out.println("Enter Id to update: ");
                        int uid=sc.nextInt();
                        sc.nextLine();

                        System.out.println("Enter new Name: ");
                        String newName=sc.nextLine();

                        System.out.println("Enter new Marks: ");
                        double newMarks=sc.nextDouble();

                        manager.updateStudent(uid,newName,newMarks);
                        break;

                    case 3:
                        System.out.println("Display Students");
                        manager.displayAll();
                        break;

                    case 4:
                        System.out.println("Exiting....");
                        sc.close();
                        return;

                    default:
                        System.out.println("Invalid Choice");
                }
            }



    }
}
*//*




class Student{
    private int id;
    private String name;
    private double marks;
    private char grade;

    public Student(int id,String name,double marks){
        this.id=id;
        this.name=name;
        this.marks=marks;
        calculateGrade();
    }

    public int getId() {return id;}
    public String getName(){return name; }
    public double getMarks(){return marks;}
    public char getGrade(){return grade;}

    public void setName(String name){
        this.name=name;
    }
    public void setMarks(double marks){
        this.marks=marks;
        calculateGrade();
    }

    private void calculateGrade(){
        if (marks>=90) grade='A';
        else if (marks>=80) grade='B';
        else if (marks>=70) grade='C';
        else if(marks>=60) grade='D';
        else grade='F';

        }

        public void display(){
        System.out.println("Id:     "+id);
        System.out.println("Name:   "+name);
        System.out.println("Marks:  "+marks);
        System.out.println("Grade:  "+grade);

    }
}

class StudentManager{

    private ArrayList<Student> students=new ArrayList<>();


    public void addStudent(Student student){
        students.add(student);
        System.out.println("Student added Successfully!");

    }
    public void updateStudent(int id,String name,double marks){
        for(Student s: students){
            if(s.getId()==id){
                 s.setName(name);
                 s.setMarks(marks);
                 System.out.println("Student updated successfully!");
                 return;
            }
        }
        System.out.println("Student not Found!");

    }

    public void displayAll(){
        for(Student s: students){
            s.display();
        }
    }
    public Student findStudent(int id){
        for(Student s: students){
            if(s.getId()==id){
                System.out.println("Student Found Successfully!");
                s.display();
            }
        }
        return null;
    }
}

class StudentDetails{
    public static void main(){
        Scanner sc=new Scanner(System.in);
        StudentManager manager=new StudentManager();

        while(true){
            System.out.println("\n1. Add Student\n2.Update Student\n3.Search Student\n4.Display Students\n5.Exit");
            int choice=sc.nextInt();

            switch (choice){
                case 1:
                    System.out.println("Enter Student Id: ");
                    int id=sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter Name: ");
                    String name=sc.nextLine();

                    System.out.println("Enter marks: ");
                    double marks=sc.nextDouble();

                    manager.addStudent(new Student(id,name,marks));
                    break;

                case 2:
                    System.out.println("Enter id to update: ");
                    int uid=sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter new name: ");
                    String newName=sc.nextLine();

                    System.out.println("Enter new Marks: ");
                    double newMarks=sc.nextDouble();

                    manager.updateStudent(uid,newName,newMarks);
                    break;

                case 3:
                    System.out.println("Enter Id to search: ");
                    int sid=sc.nextInt();
                    sc.nextLine();

                    manager.findStudent(sid);
                    break;

                case 4:
                    System.out.println("Display Students");
                    manager.displayAll();
                    break;

                case 5:
                    System.out.println("Exit....");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }

        }
    }
}






*/



import java.util.Scanner;
import java.util.ArrayList;

class Student{
    private int id;
    private String name;
    private double marks;
    private char grade;

    public Student(int id,String name,double marks){
        this.id=id;
        this.name=name;
        this.marks=marks;
        calculateGrade();
    }

    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }
    public double getMarks(){
        return marks;
    }
    public char getGrade(){
        return grade;
    }

    public void setName(String name){
        this.name=name;
    }

    public void setMarks(double marks){
        this.marks=marks;
        calculateGrade();
    }

    private void calculateGrade(){
        if (marks>=90) grade='A';
        else if(marks>=80) grade='B';
        else if(marks>=70) grade='C';
        else if(marks>=60) grade='D';
        else grade='F';
    }

    public void display(){
        System.out.println("Student Details----------");
        System.out.println("ID:     "+id);
        System.out.println("Name:   "+name);
        System.out.println("Marks:  "+marks);
        System.out.println("Grade:  "+grade);
    }
}

class StudentManager{
    private ArrayList<Student> students=new ArrayList<>();

    public void addStudent(Student s){
        students.add(s);
        System.out.println("Student Added Successfully!");

    }

    public void updateStudent(int id,String name,double marks){
        for(Student s: students){
            if(s.getId()==id){
                s.setName(name);
                s.setMarks(marks);
                System.out.println("Student updated successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

    public void display(){
        for(Student s: students){
            s.display();
        }
    }

    public void searchStudent(int id){
        for(Student s: students){
            if(s.getId()==id){
                s.display();
                System.out.println("Student found Successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

}

class StudentDetails{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        StudentManager manager=new StudentManager();

        int choice;

        do{
            System.out.println("\n1.Add Student\n2.Update Student\n3.Search Student\n4.Display Student\n5.Exit: ");
            choice=sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:
                    System.out.println("Enter Student ID: ");
                    int id=sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter Student name: ");
                    String name=sc.nextLine();

                    System.out.println("enter marks: ");
                    double marks=sc.nextDouble();

                    manager.addStudent(new Student(id,name,marks));
                    break;

                case 2:
                    System.out.println("Enter id to update: ");
                    int uid=sc.nextInt();
                    sc.nextLine();

                    System.out.println("Enter new name: ");
                    String newName=sc.nextLine();

                    System.out.println("Enter new Marks: ");
                    double newMarks=sc.nextDouble();

                    manager.updateStudent(uid,newName,newMarks);
                    break;

                case 3:
                    System.out.println("Enter id to search: ");
                    int sid=sc.nextInt();
                    sc.nextLine();

                    manager.searchStudent(sid);
                    break;

                case 4:
                    manager.display();
                    break;

                case 5:
                    System.out.println("Exiting....");
                    break;

                default:

                    System.out.println("Invalid choice!");


            }
        } while (choice!=5);
        sc.close();
    }
}