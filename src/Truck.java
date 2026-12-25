public class Truck extends Vehicle{
    public String loadCapacity;
    public String axleCount;

    public Truck(String brand, String model, String year,
                 Integer price, String city, String mileage, String loadCapacity, String axleCount) {
        super(brand, model, year, price, city, mileage);
        this.loadCapacity = loadCapacity;
        this.axleCount = axleCount;
    }
@Override
public String showInfo(){
        return "Truck = { " + super.showInfo()
                + ", Load Capacity: " + loadCapacity
                + ", Axle Count: " + axleCount + " }";
}

}
