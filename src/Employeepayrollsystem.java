import java.util.ArrayList;

abstract class Employee{
    private String name;
    private int id;

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public abstract double calculateSalary();

    @Override
    public String toString() {
        return "Employee [name="+name+", id="+id+", salary="+calculateSalary()+"]";

    }
}


class FullTimeEmployee extends Employee{
    private double monthlySalary;

    public FullTimeEmployee(String name,int id,double monthlySalary){
        super(name,id);
        this.monthlySalary=monthlySalary;
    }
    @Override
    public  double calculateSalary(){
        return  monthlySalary;

    }

}

class PartTimeEmployee extends Employee{
    private int hoursWorked;
    private double hourlyRate;
    public PartTimeEmployee(String name,int id, int hoursWorked,double hourlyRate){
         super(name,id);
         this.hoursWorked=hoursWorked;
         this.hourlyRate=hourlyRate;
    }

    @Override
    public double calculateSalary(){
        return hoursWorked*hourlyRate;
    }

    public int getHoursWorked() {
        return hoursWorked;
    }


    public double getHourlyRate() {
        return hourlyRate;
    }
}


class PayrollSystem{
    private ArrayList<Employee> employeeList;

    public PayrollSystem(){
        employeeList=new ArrayList<>();

    }
    public void addEmployee(Employee  employee){
        employeeList.add(employee);
    }

    public void removeEmployee(int id){
        Employee employeeToRemove=null;
        for(Employee employee:employeeList){
            if( employee.getId()==id){
                employeeToRemove=employee;
                break;
            }
        }

        if(employeeToRemove!=null){
            employeeList.remove(employeeToRemove);
        }
    }

    public void displayEmployee(){
        for(Employee employee:employeeList){
            System.out.println(employee);
        }

    }
}












public class Employeepayrollsystem {
    public static void main(String[] args){
        PayrollSystem payrollSystem=new PayrollSystem();
        PayrollSystemDB dbSystem = new PayrollSystemDB(); // extra




            FullTimeEmployee emp1 = new FullTimeEmployee("vikas", 1,7000.0);
            PartTimeEmployee emp2 = new PartTimeEmployee("Alexander",2,40,4000.0);
            FullTimeEmployee emp3 = new FullTimeEmployee("Ravi", 3, 12000.0);
            PartTimeEmployee emp4 = new PartTimeEmployee("Neha", 4, 20, 500.0);

            payrollSystem.addEmployee(emp1);
            payrollSystem.addEmployee(emp2);
            payrollSystem.addEmployee(emp3);
            payrollSystem.addEmployee(emp4);
             dbSystem.addEmployeeToDB(emp1);
             dbSystem.addEmployeeToDB(emp2);

             System.out.println("Employees from DB:");
            dbSystem.displayEmployeesFromDB();
            System.out.println("Initial employee details: ");
            payrollSystem.displayEmployee();
            System.out.println("Removing employee");
            payrollSystem.removeEmployee(4);
            System.out.println("Remaining employee details");
            payrollSystem.displayEmployee();


        }
    }




