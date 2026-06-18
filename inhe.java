// Base class: Employee
class Employee {
    String empName, empId, address, mailId;
    long mobileNo;

    public Employee(String empName, String empId, String address, String mailId, long mobileNo) {
        this.empName = empName;
        this.empId = empId;
        this.address = address;
        this.mailId = mailId;
        this.mobileNo = mobileNo;
    }

    public void displayEmployeeDetails() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Name: " + empName);
        System.out.println("Address: " + address);
        System.out.println("Mail ID: " + mailId);
        System.out.println("Mobile Number: " + mobileNo);
    }
}

// Derived class: Programmer
class Programmer extends Employee {
    double basicPay;

    public Programmer(String empName, String empId, String address, String mailId, long mobileNo, double basicPay) {
        super(empName, empId, address, mailId, mobileNo);
        this.basicPay = basicPay;
    }

    public void generatePaySlip() {
        double da = 0.97 * basicPay;
        double hra = 0.10 * basicPay;
        double pf = 0.12 * basicPay;
        double staffClubFund = 0.001 * basicPay;
        double grossSalary = basicPay + da + hra;
        double netSalary = grossSalary - pf - staffClubFund;

        System.out.println("=== Programmer Pay Slip ===");
        displayEmployeeDetails();
        System.out.println("Basic Pay: " + basicPay);
        System.out.println("Gross Salary: " + grossSalary);
        System.out.println("Net Salary: " + netSalary);
    }
}

// Derived class: TeamLead
class TeamLead extends Employee 
{
    double basicPay;

    public TeamLead(String empName, String empId, String address, String mailId, long mobileNo, double basicPay) {
        super(empName, empId, address, mailId, mobileNo);
        this.basicPay = basicPay;
    }

    public void generatePaySlip() {
        double da = 0.97 * basicPay;
        double hra = 0.10 * basicPay;
        double pf = 0.12 * basicPay;
        double staffClubFund = 0.001 * basicPay;
        double grossSalary = basicPay + da + hra;
        double netSalary = grossSalary - pf - staffClubFund;

        System.out.println("=== Team Lead Pay Slip ===");
        displayEmployeeDetails();
        System.out.println("Basic Pay: " + basicPay);
        System.out.println("Gross Salary: " + grossSalary);
        System.out.println("Net Salary: " + netSalary);
    }
}

// Derived class: AssistantProjectManager
class AssistantProjectManager extends Employee {
    double basicPay;

    public AssistantProjectManager(String empName, String empId, String address, String mailId, long mobileNo, double basicPay) {
        super(empName, empId, address, mailId, mobileNo);
        this.basicPay = basicPay;
    }

    public void generatePaySlip() {
        double da = 0.97 * basicPay;
        double hra = 0.10 * basicPay;
        double pf = 0.12 * basicPay;
        double staffClubFund = 0.001 * basicPay;
        double grossSalary = basicPay + da + hra;
        double netSalary = grossSalary - pf - staffClubFund;

        System.out.println("=== Assistant Project Manager Pay Slip ===");
        displayEmployeeDetails();
        System.out.println("Basic Pay: " + basicPay);
        System.out.println("Gross Salary: " + grossSalary);
        System.out.println("Net Salary: " + netSalary);
    }
}

// Derived class: ProjectManager
class ProjectManager extends Employee {
    double basicPay;

    public ProjectManager(String empName, String empId, String address, String mailId, long mobileNo, double basicPay) {
        super(empName, empId, address, mailId, mobileNo);
        this.basicPay = basicPay;
    }

    public void generatePaySlip() {
        double da = 0.97 * basicPay;
        double hra = 0.10 * basicPay;
        double pf = 0.12 * basicPay;
        double staffClubFund = 0.001 * basicPay;
        double grossSalary = basicPay + da + hra;
        double netSalary = grossSalary - pf - staffClubFund;

        System.out.println("=== Project Manager Pay Slip ===");
        displayEmployeeDetails();
        System.out.println("Basic Pay: " + basicPay);
        System.out.println("Gross Salary: " + grossSalary);
        System.out.println("Net Salary: " + netSalary);
    }
}

// Main class to test the program
public class inhe {
    public static void main(String[] args) {
        Programmer programmer = new Programmer("Alice", "P101", "123 Elm Street", "alice@mail.com", 9876543210L, 50000);
        TeamLead teamLead = new TeamLead("Bob", "TL202", "456 Oak Avenue", "bob@mail.com", 9876543211L, 75000);
        AssistantProjectManager apm = new AssistantProjectManager("Charlie", "APM303", "789 Pine Lane", "charlie@mail.com", 9876543212L, 90000);
        ProjectManager pm = new ProjectManager("David", "PM404", "101 Maple Road", "david@mail.com", 9876543213L, 120000);

        programmer.generatePaySlip();
        
        teamLead.generatePaySlip();
        
        apm.generatePaySlip();
       
        pm.generatePaySlip();
    }
}
