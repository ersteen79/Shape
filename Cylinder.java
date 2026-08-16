/**
 * A right circular cylinder defined by radius and height.
 *
 *   surface area = 2 * PI * r^2 + 2 * PI * r * h   (closed cylinder)
 *   volume       = PI * r^2 * h
 */
public class Cylinder extends Shape {

    private double radius;
    private double height;

    /**
     * Parameterized constructor.
     *
     * @param radius the radius of the circular base
     * @param height the height of the cylinder
     */
    public Cylinder(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getHeight() {
        return height;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    @Override
    public double surfaceArea() {
        return (2.0 * Math.PI * radius * radius)
             + (2.0 * Math.PI * radius * height);
    }

    @Override
    public double volume() {
        return Math.PI * radius * radius * height;
    }

    @Override
    public String toString() {
        return String.format(
                "Cylinder (radius = %.2f, height = %.2f)%n"
              + "   Surface Area: %.2f%n"
              + "   Volume:       %.2f",
                radius, height, surfaceArea(), volume());
    }
}
