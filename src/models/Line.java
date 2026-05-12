package models;

public class Line extends Geom {
    private double x0, y0, x1, y1;
    private String lineType;

    public Line(double width, String color, double x0, double y0, double x1, double y1) {
        this(width, color, x0, y0, x1, y1, "Solid");
    }

    public Line(double width, String color, double x0, double y0, double x1, double y1, String lineType) {
        super(width, color);
        setX0(x0);
        setY0(y0);
        setX1(x1);
        setY1(y1);
        setLineType(lineType);
    }

    @Override
    public void draw() {
        System.out.printf("Рисуется линия...\nЕё свойства -> \n-----------------\nТолщина: %.1f\nЦвет: %s\nТип линии: %s\nКоординаты: A(%.1f; %.1f), B(%.1f; %.1f).", width, color, lineType, x0, y0, x1, y1);
    }

    public double getY1() {
        return y1;
    }

    public void setY1(double y1) {
        this.y1 = y1;
    }

    public double getX1() {
        return x1;
    }

    public void setX1(double x1) {
        this.x1 = x1;
    }

    public double getY0() {
        return y0;
    }

    public void setY0(double y0) {
        this.y0 = y0;
    }

    public double getX0() {
        return x0;
    }

    public void setX0(double x0) {
        this.x0 = x0;
    }

    public String getLineType() {
        return lineType;
    }

    public void setLineType(String lineType) {
        this.lineType = lineType;
    }
}
