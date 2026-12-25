package shape;

public class Circle implements Shape {
    Integer radius;
    final Integer pi = 3;

    public Circle(Integer radius) {
        this.radius = radius;
    }

    @Override
    public Integer calculateArea() {
        return pi * radius * radius;
    }

    @Override
    public Integer calculatePerim() {
        return 2 * pi * radius;
    }

    @Override
    public void showInfo() {

        System.out.println("Circle area: " + calculateArea() + "\n" + "Circle perimeter: " + calculatePerim());
    }
}
