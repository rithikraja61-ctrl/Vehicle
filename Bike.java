package V1;

public class Bike extends Vehicle implements BikeInterface {
    int bikeRent=100;
    @Override
   public int book(int days)
    {
        setRent(bikeRent);
        return getRent()*days;
    }
    public void helmetIncluded()
    {
        System.out.println("Helmet Included");
    }

}
