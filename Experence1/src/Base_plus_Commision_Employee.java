public class Base_plus_Commision_Employee extends Commision_Employee {
    private double Base;

    public void setBase(double base) {
        Base = base;
    }

    public double getBase() {
        return Base;
    }

public double earning(){
        return Base + super.earning();
}
@Override
    public void Displayable_all_details() {
       super.Displayable_all_details();
       Displayable_earning();
    }
@Override
    public void Displayable_earning() {
        System.out.println("earning="+earning());
    }
}
