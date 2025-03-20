public class Salery_Employee extends Employee implements Displayable{
    Double salery , Bouns ,dedaction;

    public void setBouns(Double bouns) {
        Bouns = bouns;
    }

    public Double getBouns() {
        return Bouns;
    }

    public void setSalery(Double salery) {
        this.salery = salery;
    }

    public Double getSalery() {
        return salery;
    }

    public void setDedaction(Double dedaction) {
        this.dedaction = dedaction;
    }

    public Double getDedaction() {
        return dedaction;
    }
    public Salery_Employee(double salery ,double Bouns ,double dedaction,String name, int SSN, String address, String sex){
super( name, SSN,  address,  sex);
this.salery=salery;
        this.Bouns=Bouns;
this.dedaction=dedaction;

    }
    @Override
    public double earning(){
        return (salery + Bouns)-dedaction;
    }
    @Override
    public void Displayable_all_details(){
System.out.println( super.toString());
        System.out.println(toString());
    }
    @Override
    public  void Displayable_earning(){
        System.out.println(earning());
    }
    public String toString(){
        return "Salery_Employee("+"salery"+salery+"Bouns"+Bouns+"dedaction"+dedaction ;
    }
}
