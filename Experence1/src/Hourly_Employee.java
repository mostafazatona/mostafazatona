public class Hourly_Employee extends Employee implements Displayable {
    private Double hour_rate;
    private Double num_of_hours;

    public void setNum_of_hours(Double num_of_hours) {
        this.num_of_hours = num_of_hours;
    }

    public Double getNum_of_hours() {
        return num_of_hours;
    }

    public void setHour_rate(Double hour_rate) {
        this.hour_rate = hour_rate;
    }

    public Double getHour_rate() {
        return hour_rate;
    }
    @Override
    public double earning(){
        return hour_rate * num_of_hours;
    }
    @Override
    public String toString(){
        return "Hourly_Employee{"+"hour_rate"+hour_rate+"num_of_hours"+num_of_hours;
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
}
