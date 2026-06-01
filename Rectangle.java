public class Rectangle {
    // Thuộc tính private
    private double width;
    private double height;

    // Constructor
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // Getter (tùy chọn)
    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    // Phương thức tính diện tích
    public double getArea() {
        return width * height;
    }

    // Phương thức tính chu vi
    public double getPerimeter() {
        return 2 * (width + height);
    }

    // Phương thức in thông tin
    public void printInfo() {
        System.out.println("Width: " + width + ", Height: " + height +
                ", Area: " + getArea() + ", Perimeter: " + getPerimeter());
    }

    // Main test
    public static void main(String[] args) {
        Rectangle r = new Rectangle(4.5, 3.2);
        r.printInfo();
    }
}