
public abstract class Employee {
    String name ;
    int SSN;
    String address;
    String sex;

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setSSN(int SSN) {
        this.SSN = SSN;
    }

    public int getSSN() {
        return SSN;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getAddress() {
        return address;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public String getSex() {
        return sex;
    }
public Employee(){

}
    public  Employee (String name, int SSN, String address, String sex) {
        this.name = name;
        this.address = address;
        this.SSN=SSN;
        this.sex= sex;
    }
    public abstract double earning();
    @Override
    public  String toString() {
        return "Employee(" + "name" + name + "address" + address + "SSN" + SSN + "sex" + sex;
    }
}
