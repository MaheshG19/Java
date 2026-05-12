import java.io.*;
import java.util.*;
import java.util.Scanner;

class Employeee implements Serializable{
    int id;
    String name;
    double salary;

    Employeee(int id,String name,double salary){
        this.id=id;
        this.name=name;
        this.salary=salary;
    }

    void display(){
        System.out.println("Id: "+id);
        System.out.println("Name: "+name);
        System.out.println("Salary: "+salary);

    }
}

class EmployeeFileHandlingOperations {

    static final String FileName="employee.txt";

    static void addEmployee() {
        Scanner sc = new Scanner(System.in);
        try {
            FileWriter fw = new FileWriter(FileName, true);
            BufferedWriter bw = new BufferedWriter(fw);

            System.out.println("Id: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.println("name: ");
            String name = sc.nextLine();

            System.out.println("salary: ");
            double salary = sc.nextDouble();

            bw.write(id + "," + name + "," + salary);
            bw.newLine();

            bw.close();


        } catch (IOException e) {
            System.out.println("Error file writing");
        }
    }
        static void displayEmployee() {
            try {
                FileReader fr = new FileReader(FileName);
                BufferedReader br = new BufferedReader(fr);

                String line;

                System.out.println("Employee records");

                while ((line = br.readLine()) != null) {

                    String[] data = line.split(",");

                    int id = Integer.parseInt(data[0]);
                    String name = data[1];
                    double salary = Double.parseDouble(data[2]);

                    Employeee e = new Employeee(id, name, salary);
                    e.display();

                }
                br.close();
            } catch (FileNotFoundException e) {
                System.out.println("File Not Found");
            } catch (IOException e) {
                System.out.println("Error file reading");
            }

        }

        public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int choice;

        do{
            System.out.println("\n1.Add\n2.Display\n3.Exit");
            choice=sc.nextInt();
            sc.nextLine();

            switch(choice){

                case 1:
                    addEmployee();
                    break;

                case 2:
                    displayEmployee();
                    break;

                case 3:
                    System.out.println("Exiting.....");
                    break;

                default:
                    System.out.println("Invlaid choice");

            }


        }while(choice!=3);
        }
    }