package shape;

public class Rectangle implements Shape {
    Integer height;
    Integer width;

    public Rectangle(Integer height, Integer width) {
        this.height = height;
        this.width = width;
    }

    @Override
    public Integer calculateArea() {
        return height * width;
    }

    @Override
    public Integer calculatePerim() {
        return (height + width) * 2;
    }

    @Override
    public void showInfo() {
        System.out.println("Rectangle area: " + calculateArea() + "\n" + "Rectangle perimeter: " + calculatePerim());
    }
}
