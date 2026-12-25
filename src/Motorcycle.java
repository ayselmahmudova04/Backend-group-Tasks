public class Motorcycle extends Vehicle {
    public String engineVolume;
    public String hasBox;

    public Motorcycle(String brand, String model, String year,
                      Integer price, String city, String mileage, String engineVolume, String hasBox) {
        super(brand, model, year, price, city, mileage);
        this.engineVolume = engineVolume;
        this.hasBox = hasBox;
    }

    @Override
    public String showInfo(){
        return "Motorcycle = { " + super.showInfo()
                + ", Engine Volume: " + engineVolume
                + ", Has Box: " + hasBox + " }";
    }
}
