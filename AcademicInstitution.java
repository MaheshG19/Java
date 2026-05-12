import java.util.Scanner;

class Staff{
    private String name;
    private String DOJ;
    private int id;

    public Staff(String name, String DOJ, int id){
        this.name=name;
        this.DOJ=DOJ;
        this.id=id;
    }
    public String getName(){
        return name;
    }
    public String getDOJ(){
        return DOJ;

    }

    public int getId(){
        return id;
    }

    public void display(){
        System.out.println("Staff Id: "+id);
        System.out.println("Name: "+name);
        System.out.println("Date-of-Joining: "+DOJ);
    }

}

class Professor extends Staff{
    private  String specialization;
    private double salary;

    public Professor(String name,String DOJ, int id, String specialization, double salary){
        super(name,DOJ,id);
        this.specialization=specialization;
        this.salary=salary;
    }

    public String getSpecialization(){
        return specialization;
    }
    public double getSalary(){
        return salary;
    }
    @Override
    public void display(){
        super.display();

        System.out.println("Specialization: "+specialization);
        System.out.println("Salary: "+salary);
    }
}

class HOD extends Professor{

    private double departmentAllowance;

    public HOD(String name,String DOJ, int id, String specialization, double salary, double departmentAllowance){
        super(name,DOJ,id,specialization,salary);
        this.departmentAllowance=departmentAllowance;
    }

    public double getDepartmentAllowance(){
        return departmentAllowance;
    }

    @Override
    public void display(){
        super.display();

        System.out.println("Department Allowance: "+departmentAllowance);
    }
}

public class AcademicInstitution {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter HOD name: ");
        String name=sc.nextLine();
        System.out.println("Enter Id: ");
        int id=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter Date of Joining: ");
        String doj=sc.nextLine();
        System.out.println("Enter Specialization: ");
        String specialization=sc.nextLine();
        System.out.println("Enter Salary: ");
        double salary=sc.nextDouble();
        System.out.println("Enter Department Allowance: ");
        double departmentAllowance=sc.nextDouble();

        HOD h=new HOD(name,doj,id,specialization,salary,departmentAllowance);

        System.out.println("----------HOD Details----------");

        Staff s=h;
        s.display();

        sc.close();
    }

}
