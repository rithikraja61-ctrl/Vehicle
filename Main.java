package V1;

public class Main {
    public static void main(String args[]) {
        CustomerInterface c1 =new Customer();
        CustomerInterface c2 =new Customer();
        BikeInterface bike=new Bike();
        CarInterface car=new Car();
        c1.setVehicleType("Bike");
        c2.setVehicleType("Car");
        c1.setVehicleNo(12345);
        c2.setVehicleNo(56789);
        c1.setRentalDays(3);
        c2.setRentalDays(3);
        if(c1.getVehicleType()=="Car")
        {
            System.out.println("===== CUSTOMER 1: CAR =====");
            System.out.println("Booking Successful");
            car.setVehicleNo(c1.getVehicleNo());
            System.out.print("Rentel Days: ");
            System.out.print(c1.getRentalDays());
            System.out.println();
            System.out.print("Rent :");
            System.out.print(car.book(c1.getRentalDays()));
            System.out.println();
            car.driverIncluded();

        }
        else if(c2.getVehicleType()=="Car")
        {
            System.out.println("===== CUSTOMER 2: CAR =====");
            System.out.println("Booking Successful");
            car.setVehicleNo(c2.getVehicleNo());
            System.out.print("Rentel Days: ");
            System.out.print(c2.getRentalDays());
            System.out.println();
            System.out.print("Rent :");
            System.out.println(car.book(c2.getRentalDays()));
            car.driverIncluded();

        }
        if(c1.getVehicleType()=="Bike")
        {
            System.out.println("===== CUSTOMER 1: BIKE =====");
            System.out.println("Booking Successful");
            bike.setVehicleNo(c1.getVehicleNo());
            System.out.print("Rentel Days: ");
            System.out.print(c1.getRentalDays());
            System.out.println();
            System.out.print("Rent :");
            System.out.println(bike.book(c1.getRentalDays()));
            bike.helmetIncluded();

        }
        else if(c2.getVehicleType()=="Bike")
        {
            System.out.println("===== CUSTOMER 2: BIKE =====");
            System.out.println("Booking Successful");
            bike.setVehicleNo(c2.getVehicleNo());
            System.out.print("Rentel Days: ");
            System.out.print(c2.getRentalDays());
            System.out.println();
            System.out.print("Rent :");
            System.out.println(car.book(c2.getRentalDays()));
            bike.helmetIncluded();

        }
    }
}
