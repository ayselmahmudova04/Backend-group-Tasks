public class Car extends Vehicle{
    public String doorCount;
    public String fuelType;
    public String transmission;


    public Car(String brand, String model, String year,
               Integer price, String city, String mileage, String doorCount, String fuelType, String transmission) {
        super(brand, model, year, price, city, mileage);
        this.doorCount = doorCount;
        this.fuelType = fuelType;
        this.transmission = transmission;
    }

    @Override
    public String showInfo(){
        return "Car = { " + super.showInfo()
                + ", Door Count: " + doorCount
                + ", Fuel Type: " + fuelType + ", Transmission: "+  transmission+ " }";
    }

}
