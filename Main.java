import java.util.*;
import java.io.*;
class Student{
    String enroll, name, branch;
    int roll;
    public Student(String enroll, String name, int roll, String branch){
        this.enroll = enroll;
        this.name = name.split(" ")[0];
        this.roll = roll;
        this.branch = branch;
    }
    public void display(){
        System.out.println("Branch: "+branch+"\nEnrollment No: "+enroll+"\nName: "+name+"\n Roll No.: "+roll );
    }
}
public class Main{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();
        while(true){
            System.out.println("\n---Menu---");
            System.out.println("1. Add Student \n2. Display All\n3. Search(by Enrollment No.)\n4. Update \n5. Delete\n6. Sort (by Branch)\n0. Exit ");
            System.out.println("Enter Choice: ");
            int ch = Integer.parseInt(sc.nextLine());
            if(ch == 1){
                System.out.println("Enrollment No.: ");
                String e = sc.nextLine();
                System.out.println("Name: ");
                String n = sc.nextLine();
                System.out.println("Roll No.: ");
                int r = Integer.parseInt(sc.nextLine());
                System.out.println("Branch: ");
                String b = sc.nextLine();
                list.add(new Student(e, n, r, b));
                System.out.println("Student Addes Successfully!");
            }
            else if(ch == 2){
                if(list.isEmpty())
                    System.out.println("No data Found");
                for(Student s : list)
                    s.display();
            }
            else if(ch == 3){
                System.out.println("Enter the Enrollment No. to Search: ");
                String searchEnroll = sc.nextLine();
                boolean found = false;
                for(Student s : list){
                    if(s.enroll.toUpperCase().equals(searchEnroll.toUpperCase())){
                        System.out.println("Student Found: ");
                        s.display();
                        found = true;
                        break;
                    }
                }
                if(!found)
                    System.out.println("No Student found with this Enrollment No.: "+searchEnroll);
            }
            else if(ch == 4){
                System.out.println("Enter the Enrollment No. to update its information: ");
                String updatekey = sc.nextLine();
                boolean found = false;
                for(Student s : list){
                    if(s.enroll.toUpperCase().equals(updatekey.toUpperCase())){
                        found = true;
                        System.out.println("Student Found. What do you want to Update?");
                        System.out.println("1. Name\n2. Roll No.\n3. Branch\n4. Enrollment No.");
                        System.out.println("Enter Sub-Choice: ");
                        int subCh = Integer.parseInt(sc.nextLine());
                        if(subCh == 1){
                            System.out.println("Enter Nee Name: ");
                            s.name = sc.nextLine();
                        }
                        else if(subCh == 2){
                            System.out.println("Enter New Roll No.: ");
                            s.roll = Integer.parseInt(sc.nextLine());
                        }
                        else if(subCh == 3){
                            System.out.println("Enter New Branch: ");
                            s.branch = sc.nextLine();
                        }else if (subCh == 4) {
                            System.out.print("Enter New Enroll No: ");
                            s.enroll = sc.nextLine();
                        }
                        else{
                            System.out.println("Invalid Choice");
                        }
                        System.out.println("Update Successful!");
                        break;
                    }
                }
                if(!found)
                    System.out.println("Student Not Found!");
            }
            else if(ch == 5){
                System.out.println("Enter EnrollMent No Delete: ");
                String deleteKey = sc.nextLine();
                boolean removed = false;
                for(int i = 0;i < list.size();i++){
                    if(list.get(i).enroll.toUpperCase().equals(deleteKey.toUpperCase())){
                        list.remove(i);
                        removed = true;
                        System.out.println("Delete!");
                        break;
                    }
                }
                if(!removed)
                    System.out.println("Not Found!");
            }
            else if(ch == 6){
                if(!list.isEmpty()){
                    list.sort(Comparator.comparing(s->s.branch));
                    System.out.println("Sorted By Branch!");
                }
            }
            else if(ch == 0){
                break;
            }
        }
    }
}
