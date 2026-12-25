public class Announcement {
    public String city;
    public String brand;
    public String model;
    public Integer year;
    public String color;
    public Integer mileage;
    public String engine;
    public Boolean isNew;
    public String transmission;
    public String numberOfSeats;
    public String vehicleCondition;
    public String MarketSpecification;

    public Announcement(String city, String brand, String model, Integer year, String color,
                        Integer mileage, String engine, Boolean isNew, String transmission, String numberOfSeats, String vehicleCondition, String marketSpecification) {
        this.city = city;
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.color = color;
        this.mileage = mileage;
        this.engine = engine;
        this.isNew = isNew;
        this.transmission = transmission;
        this.numberOfSeats = numberOfSeats;
        this.vehicleCondition = vehicleCondition;
        MarketSpecification = marketSpecification;
    }

    @Override
    public String toString() {
        return "Announcement{" +
                "city='" + city + '\'' +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", year=" + year +
                ", color='" + color + '\'' +
                ", mileage=" + mileage +
                ", engine='" + engine + '\'' +
                ", isNew=" + isNew +
                ", transmission='" + transmission + '\'' +
                ", numberOfSeats='" + numberOfSeats + '\'' +
                ", vehicleCondition='" + vehicleCondition + '\'' +
                ", MarketSpecification='" + MarketSpecification + '\'' +
                '}';
    }
}
