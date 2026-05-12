/*
 class Salary {
    protected int EmpID;
    protected String Name;
    protected double BasicSalary;

    Salary(int EmpID,String Name,double BasicSalary){
        this.EmpID=EmpID;
        this.Name=Name;
        this.BasicSalary=BasicSalary;
    }

    double calculateSalary(){
        return BasicSalary;
    }

    double calculateBonus(){
        return 0;

    }

    void getPayslip(){
        System.out.println("----------Payslip----------");
        System.out.println("ID:     "+EmpID);
        System.out.println("Name:   "+Name);
        System.out.println("Basic Salary:   "+BasicSalary);
        System.out.println("Bonus:  "+calculateBonus());
        System.out.println("Total Salary:   "+(calculateSalary()+calculateBonus()));
        System.out.println();
    }
}
class FullTime extends Salary{
    private double allowance;



    FullTime(int EmpID,String Name,double BasicSalary,double allowance){
        super(EmpID,Name,BasicSalary);
        this.allowance=allowance;
        System.out.println("Full-Time Employee");

    }


    @Override
    double calculateSalary(){
        return BasicSalary+allowance;
    }

    @Override
    double calculateBonus(){
        return BasicSalary*0.10;
    }
}
class PartTime extends Salary{

    private int HourlyWorked;
    private double HourlyRate;


    PartTime(int EmpID,String Name,int HourlyWorked,double HourlyRate){
        super(EmpID,Name,0);
        this.HourlyWorked=HourlyWorked;
        this.HourlyRate=HourlyRate;
        System.out.println("Part-Time Employee");

    }

    double calculateSalary(){
        return HourlyWorked*HourlyRate;
    }

    double calculateBonus(){
        return calculateSalary()*0.5;
    }


}
public class Payroll{

    public static void main(String[] args){
        FullTime ft=new FullTime(101,"Mahesh",100000,8000);

        ft.getPayslip();

        PartTime pt=new PartTime(102,"Rakshita",80,500);

        pt.getPayslip();
    }

}
*/

class Salary{
    private int id;
    private String name;
    protected double BasicSalary;

    Salary(int id,String name,double BasicSalary){
        this.id=id;
        this.name=name;
        this.BasicSalary=BasicSalary;
    }

    double calculateSalary(){
        return BasicSalary;
    }
    double calculateBonus(){
        return 0;
    }

    void display(){
        System.out.println("----------Payroll----------");
        System.out.println("ID:     "+id);
        System.out.println("Name:   "+name);
        System.out.println("Basic Salary:   "+BasicSalary);
        System.out.println("Bonus:  "+calculateBonus());
        System.out.println("Total Salary:   "+(calculateSalary()+calculateBonus()));
    }
}

class FullTime extends Salary{
    private double allowance;

    FullTime(int id,String name,double BasicSalary,double allowance){
        super(id,name,BasicSalary);
        this.allowance=allowance;
        System.out.println("Full Time");

    }

    @Override
double calculateSalary(){
        return BasicSalary+allowance;
    }
@Override
    double calculateBonus(){
        return BasicSalary*0.10;
    }

    @Override
    void display(){
        super.display();
        System.out.println("Allowance:  "+allowance);
    }
}

class PartTime extends Salary{
    private double HourlyWorked;
    private double HourlyRated;

    PartTime(int id,String name,double HourlyWorked,double HourlyRated){
        super(id,name,0);
        this.HourlyWorked=HourlyWorked;
        this.HourlyRated=HourlyRated;
    }

    @Override
    double calculateSalary(){
        return HourlyWorked*HourlyRated;

    }

    @Override
    double calculateBonus(){
        return calculateSalary()*0.5;
    }
    @Override
    void display(){
        super.display();
        System.out.println("HourlyWorked:   "+HourlyWorked);
        System.out.println("HourlyRated:    "+HourlyRated);
    }
}

public class Payroll{
    public static void main(String[] args){
        FullTime f=new FullTime(101,"Mahesh G",120000,3000);
        f.calculateSalary();
        f.calculateBonus();
        f.display();

        PartTime p=new PartTime(202,"RP",80,1000);
        p.calculateSalary();
        p.calculateBonus();
        p.display();
    }
}
