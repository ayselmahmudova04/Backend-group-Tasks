public class Vehicle {
    public String brand;
    public String model;
    public String year;
    public Integer price;
    public String city;
    public String mileage;

    public Vehicle(String brand, String model, String year,
                   Integer price, String city, String mileage) {
        this.brand = brand;
        this.model = model;
        this.year = year;
        this.price = price;
        this.city = city;
        this.mileage = mileage;
    }

    public  String showInfo(){
        return "Brand: " + brand + ", Model: " + model
                + ", Year: " + year + ", Price: " + price;
    }

}

