package models;

public class Ellipse2D extends Geom {
    private double x, y;
    private double height;

    public Ellipse2D(double width, String color, double x, double y, double height) {
        super(width, color);
        setX(x);
        setY(y);
        setHeight(height);
    }

    @Override
    public void draw() {
        System.out.printf("Рисуется эллипс -> Его свойства -> \n-------------\nТолщина: %.1f\nЦвет: %s\nКоординаты верхнего левого угла: x - %.1f, y - %.1f\nВысота: %.1f", width, color, x, y, height);
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public double getY() {
        return y;
    }

    public void setY(double y) {
        this.y = y;
    }

    public double getX() {
        return x;
    }

    public void setX(double x) {
        this.x = x;
    }
}
