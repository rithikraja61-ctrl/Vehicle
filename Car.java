package V1;

public class Car extends Vehicle implements CarInterface {
    int carRent=500;
    public void driverIncluded()
    {
    System.out.println("Driver Included");
    }
    @Override
    public int book(int days)
    {
        setRent(this.carRent);
        return getRent()*days;
    }
}
