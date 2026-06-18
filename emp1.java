class emp1
{
    String empname;
    String id;
    String add;
    String mail;
    long mob;

    emp1(String empname,int id,String add,String mail,long mob)
    {
        this.empname=empname;
        this.id=id;
        this.add=add;
        this.mail=mail;
        this.mob=mob;
    }
    void display()
    {
        System.out.println(empname);
        System.out.println(id);
        System.out.println(add);
        System.out.println(mail);
        System.out.println(mob);
    }
}
class Programmer extends emp1
{
    double basicpay;
    Programmer(String empname,int id,String add,String mail,long mob,double basicpay)
    {
        super(empname,id,add,mail,mob);
        this.basicpay=basicpay;
    }
    void generateslip()
    {
        double da=0.97*basicpay;
        double hra=0.10*basicpay;
        double pf=0.12*basicpay;
        double staffclubfund=0.001*basicpay;
        double grosssal=basicpay+da+hra;
        double netsal=grosssal-pf-staffclubfund;
    
    displayemp()
        System.out.println(basicpay);
        System.out.println(grossSalary);
        System.out.println(netsalary);

    }
}
class Teamlead extends emp1
{
    double basicpay;
    TeamLead(String empName, String empId, String address, String mailId, long mobileNo, double basicPay)
    {
        super(empName, empId, address, mailId, mobileNo);
        this.basicpay=basicpay;
    }
    public void generatePaySlip() {
        double da = 0.97 * basicPay;
        double hra = 0.10 * basicPay;
        double pf = 0.12 * basicPay;
        double staffClubFund = 0.001 * basicPay;
        double grossSalary = basicPay + da + hra;
        double netSalary = grossSalary - pf - staffClubFund;
        displayEmployeeDetails();
        System.out.println("Basic Pay: " + basicPay);
        System.out.println("Gross Salary: " + grossSalary);
        System.out.println("Net Salary: " + netSalary);
    }

}
class AssistantProjectManager extends emp1
{
    double basicpay;
    A
}