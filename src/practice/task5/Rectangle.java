package practice.task5;

public class Rectangle extends Figure {
    private double height;
    private double width;

public Rectangle(double height, double width) {
    this.height = height;
    this.width = width;
}

    @Override
    public double area() {
        return height * width;
    }

    @Override
    public double perimeter() {
        return (height + width) * 2;
    }

    public double diagonal() {
    return Math.hypot(height, width);
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        this.width = width;
    }
}
