package V1;

public class Vehicle extends BasicFunction implements VehicleInterface{

    public int book(int days)
    {
        return days*getRent();
    }
   public int cancel()
    {
        return getRent();
    }
}
