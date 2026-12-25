public class ElectricCar extends Car{
    public String batteryCapacity;
    public String range;

    public ElectricCar(String brand, String model, String year, Integer price,
                       String city, String mileage, String doorCount, String fuelType, String transmission,
                       String batteryCapacity, String range) {
        super(brand, model, year, price, city, mileage, doorCount, fuelType, transmission);
        this.batteryCapacity = batteryCapacity;
        this.range = range;
    }

    @Override
    public String showInfo() {
        return "ElectricCar = { " + super.showInfo()
                + ", Battery Capacity: " + batteryCapacity
                + ", Range: " + range + " }";
    }


}
