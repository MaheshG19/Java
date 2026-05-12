import java.util.Scanner;

public class Employee {

    int EmpId;
    String name;
    String dob;

    void getEmpDetails(){

        Scanner sc= new Scanner(System.in);

        System.out.println("Enter Employee ID: ");
        EmpId=sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Employee Name: ");
        name=sc.nextLine();

        System.out.println("Enter Date of Birth: ");
        dob=sc.nextLine();
    }

    void showEmpDetails(){

        System.out.println("----------Emp Details----------");
        System.out.println("ID:         "+EmpId);
        System.out.println("Name:       "+name);
        System.out.println("DOB:        "+dob);
    }
    public static void main(String [] args){
        SalesManager sm=new SalesManager();

        sm.getSalesManagerDetails();
        sm.showSalesManagerDetails();
    }

}
class Manager extends Employee{
    double salary;

    void getManagerDetails(){
        getEmpDetails();

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter Salary: ");
        salary=sc.nextDouble();
    }
    void showManagerDetails(){
        showEmpDetails();

        System.out.println("Salary:         "+salary);

    }


}
class SalesManager extends Manager{
    double commission;

    void getSalesManagerDetails(){
        getManagerDetails();

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter Commission: ");
        commission=sc.nextDouble();

    }

    void showSalesManagerDetails(){
        showManagerDetails();

        System.out.println("Commission:         "+commission);

    }
}

