package models;

public class Rect extends Geom {
    private double x0, y0, x1, y1;

    public Rect(double width, String color, double x0, double y0, double x1, double y1) {
        super(width, color);
        setX0(x0);
        setY0(y0);
        setX1(x1);
        setY1(y1);
    }

    @Override
    public void draw() {
        System.out.printf("Рисуется прямоугольник... Его свойства -> \n-------------------------\nКоординаты: A(%.1f; %.1f), B(%.1f; %.1f)\nТолщина ребёр: %.1f\nЦвет ребер: %s", x0, y0, x1, y1, width, color);
    }

    public double getX0() {
        return x0;
    }

    public void setX0(double x0) {
        if (x0 < 0) {
            this.x0 = Math.abs(x0);
        } else {
            this.x0 = x0;
        }
    }

    public double getY0() {
        return y0;
    }

    public void setY0(double y0) {
        if (y0 < 0) {
            this.y0 = Math.abs(y0);
        } else {
            this.y0 = y0;
        }
    }

    public double getX1() {
        return x1;
    }

    public void setX1(double x1) {
        if (x1 < 0) {
            this.x1 = Math.abs(x1);
        } else {
            this.x1 = x1;
        }
    }

    public double getY1() {
        return y1;
    }

    public void setY1(double y1) {
        if (y1 < 0) {
            this.y1 = Math.abs(y1);
        } else {
            this.y1 = y1;
        }
    }
}
