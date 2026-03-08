import java.util.*;
import java.io.*;
class Student{
    int id;
    String name;
    int marks;
    Student(int id,String name,int marks)
    {
        this.id=id;
        this.name=name;
        this.marks=marks;
    }
    String getGrade()
    {
        if(marks>=90) return "A";
        else if(marks>=75) return "B";
        else if(marks>=50) return "c";
        else return "Fail";

    }
    void display()
    {
        System.out.println(id+" | "+name+" | "+marks+" | Grade: "+getGrade());

    }
    }
    public class studentManagement
    {
        
        static ArrayList<Student> list=new ArrayList<>();
        static Scanner sc=new Scanner(System.in);
        static void login()
        {
            System.out.println("----LOGIN----");
            System.out.print("Username: ");
            String u=sc.next();
            System.out.print("Password: ");

            String p=sc.next();

            if(u.equals("admin") && p.equals("1234"))
            {
                System.out.println("Login Successful");
            }
            else{
                System.out.println("Invalid login");
                System.exit(0);
            }
        }
        static void addStudent()
        {
            System.out.print("Enter ID: ");
            int id=sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name=sc.nextLine();

            System.out.print("Enter Marks: ");
            int marks=sc.nextInt();

            list.add(new Student(id,name,marks));
            System.out.println("Student Added");
        }
        static void viewStudents()
        {
            if(list.isEmpty())
            {
                System.out.println("No records");
                return;
            }
            for(Student s:list)
            {
                s.display();
            }
        }
        static void searchStudents()
        {
            System.out.print("Enter ID: ");
            int id=sc.nextInt();

            for(Student s:list)
            {
                if(s.id==id)
                {
                    s.display();
                    return;
                }
            }
            System.out.println("Student not found");

        }
        static void saveToFile() throws Exception
        {
            try(FileWriter fw=new FileWriter("student.txt",true))
            {
            for(Student s:list)
            {
                fw.write(s.id+", "+s.name+" ,"+s.marks+"\n");
            }
            System.out.println("Data saved to file");
            }
            catch(Exception e){
                System.out.println("Error saving to file:"+e.getMessage());
            }
        }
        public static void main(String[] args) throws Exception{
            login();
            while(true)
            {
                System.out.println("\n1 Add Student");
                System.out.println("2 View Students");
                System.out.println("3 Search Students");
                System.out.println("4 Save to file");
                System.out.println("5.Exit");
                System.out.print("Enter choice: ");
                int ch=sc.nextInt();
                switch(ch)
                {
                    case 1:addStudent();
                    break;
                    case 2:viewStudents();
                    break;
                    case 3:searchStudents();
                    break;
                    case 4:saveToFile();
                    break;
                    case 5:System.exit(0);
                    default:
                        System.out.println("Invalid choice");

                }
            }
        }
    }
    
