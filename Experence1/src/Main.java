//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

Department d1= new Department(1,"system info ");

Salery_Employee se= new Salery_Employee(2000,500,50,"hassen",1200,"giza","male");
d1.add_Employee(se);
Hourly_Employee he =new Hourly_Employee();
d1.add_Employee(se);
Commision_Employee ce =new Commision_Employee();
d1.add_Employee(ce);
System.out.println(d1.getemployeecount());
        d1.print_all_details();



        }
    }
