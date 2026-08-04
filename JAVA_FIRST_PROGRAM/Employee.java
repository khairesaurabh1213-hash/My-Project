public class Employee {
    int id;
    String name;
    long MobNo;
    String email;
    double salary;
    String Designation;

       public void UpdateSalary(double amt) 
       {
        salary = amt;
        System.out.println(salary);
       }
        public void UpdateDesignation(String des)
        {
            Designation = des;
            System.out.println(Designation);
        }
        public void UpdateMobNo(long mob)
        {
            MobNo = mob;
            System.out.println(MobNo);
    
        }
       public void display()
       {
        System.out.println("Employee ID: "+id);
        System.out.println("Employee Name: "+name);
        System.out.println("Employee Mobile No: "+MobNo);
        System.out.println("Employee Email: "+email);
        System.out.println("Employee Salary: "+salary);
        System.out.println("Employee Designation: "+Designation);
       }

       public static void main(String[] args) {
        Employee emp = new Employee();
        emp.id = 101;
        emp.name = "John Doe";
        emp.MobNo = 1234567890L;
        emp.email = "johndoe@example.com";
        emp.salary = 50000.0;
        emp.Designation = "Software Engineer";
        emp.display();
       }
    }



    

