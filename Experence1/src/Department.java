import java.util.ArrayList;

public class Department {
    private int dno;
    private String dname;
    ArrayList<Employee> emplist;

    public Department() {

    }


    public Department(int dno, String dname) {
        this.dno = dno;
        this.dname = dname;
        emplist = new ArrayList<Employee>();

    }
    public void setdno ( int dno){
        this.dno = dno;
    }

    public int getdno () {
        return dno;
    }

    public void setdname (String dname){
        this.dname = dname;
    }

    public String getdname () {
        return dname;
    }

    public void add_Employee(Employee e) {
        emplist.add(e);
    }

    public void remove_Employee(int idx) {
        emplist.remove(idx);
    }

    public int getemployeecount() {
        return emplist.size();
    }

    public void print_all_details() {
        for (int i = 0; i < emplist.size(); i++) {
            System.out.println(emplist.get(i).getSSN() + " " + emplist.get(i).getName() + " " + emplist.get(i).getSex());

            if (emplist.get(i) instanceof Salery_Employee) {
                ((Salery_Employee) emplist.get(i)).Displayable_all_details();

                if (emplist.get(i) instanceof Hourly_Employee) {
                    ((Hourly_Employee) emplist.get(i)).Displayable_all_details();

                    if (emplist.get(i) instanceof Commision_Employee) {
                        ((Commision_Employee) emplist.get(i)).Displayable_all_details();


                    }
                }

            }
        }



        }
    }
