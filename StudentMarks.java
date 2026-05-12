/*
import java.util.Scanner;

class MarksOutOfBoundException extends Exception{
    public MarksOutOfBoundException(String message){
        super(message);
    }
}

public class StudentMarks {

    static void checkMarks(int marks) throws MarksOutOfBoundException{

        if(marks>100){
            throw new MarksOutOfBoundException("Marks out of bound! Cannot exceed 100");
        }else{
            System.out.println("Marks are valid!");
        }
    }

    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        try{
            System.out.println("Enter roll no: ");
            int roll=sc.nextInt();
            sc.nextLine();

            System.out.println("Enter marks: ");
            int marks=sc.nextInt();

            checkMarks(marks);

            System.out.println("Roll no: "+roll+ ",Marks: "+marks);


        }
        catch (MarksOutOfBoundException e){
            System.out.println("Exception "+e.getMessage());
        }
        catch (Exception e){
            System.out.println("Invalid Input!");
        }
        sc.close();
    }



}
*/

import java.util.Scanner;

class MarksOutOfBoundException extends Exception{
    public MarksOutOfBoundException(String message){
        super(message);
    }
}

class StudentMarks{
    static void checkMarks(int marks) throws MarksOutOfBoundException {
        if (marks > 100) {
            throw new MarksOutOfBoundException("Marks Out of Bound! Marks Cannot exceeds 100!");
        } else {
            System.out.println("Marks are valid!");
        }
    }

        public static void main(String[] args){
            Scanner sc=new Scanner(System.in);

            try {
                System.out.println("Enter roll: ");
                int roll=sc.nextInt();
                sc.nextLine();

                System.out.println("Enter marks: ");
                int marks=sc.nextInt();

                checkMarks(marks);

                System.out.println("Roll: "+roll+"\nMarks: "+marks);

            }

            catch (MarksOutOfBoundException e){
                System.out.println("Exception: "+e.getMessage());
            }
            catch(Exception e){
                System.out.println("Invalid Input!");
            }
            sc.close();
        }

}
