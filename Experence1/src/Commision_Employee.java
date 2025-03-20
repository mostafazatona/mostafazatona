
public class Commision_Employee extends Employee implements Displayable {
    private double gross_salery;
    private double Commision_rate;

    public void setGross_salery(double gross_salery) {
        this.gross_salery = gross_salery;
    }

    public double getGross_salery() {
        return gross_salery;
    }

    public void setCommision_rate(double commision_rate) {
        Commision_rate = commision_rate;
    }

    public double getCommision_rate() {
        return Commision_rate;
    }

    @Override
    public double earning() {
return gross_salery *Commision_rate;
    }
    @Override
    public String toString(){
     return   "Commision_Employee{"+"gross_salery"+gross_salery+"Commision_rate"+Commision_rate;
    }
@Override
    public void Displayable_all_details() {
        System.out.println(super.toString());
        System.out.println(toString());
    }
@Override
    public void Displayable_earning() {
        System.out.println(earning());
    }
}