package models;

public abstract class Geom {
    protected double width;
    protected String color;
    private static final double MIN_WIDTH = 0;

    public Geom(double width, String color) {
        setWidth(width);
        setColor(color);
    }

    public abstract void draw();

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) {
        if (width < MIN_WIDTH) {
            throw new IllegalArgumentException("Not correct width. Min width is " + MIN_WIDTH);
        } else {
            this.width = width;
        }
    }

    public double getMIN_WIDTH() {
        return MIN_WIDTH;
    }
}
