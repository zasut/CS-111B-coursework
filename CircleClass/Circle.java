package CircleClass;

public class Circle {
    double x;
    double y;
    double radius;

    public Circle(double x, double y, double radius) {
        this.x = x;
        this.y = y;
        this.radius = radius;
    }

    public void setX(double Xvalue) {
        x = Xvalue;
    }

    public double getX() {
        return x;
    } 

    public void setY(double Yvalue) {
        y = Yvalue;
    }

    public double getY() {
        return y;
    }

    public void setRadius(double Radiusvalue) {
        radius = Radiusvalue;
    }

    public double getRadius() {
        return radius;
    }

    public double getArea() {
        return Math.PI * (radius * radius);
    }

    public boolean doesOverlap(Circle otherCircle) {
        double distance = Math.hypot(this.x - otherCircle.x, this.y - otherCircle.y);
        return (this.radius + otherCircle.radius) >= distance;
    }


}


