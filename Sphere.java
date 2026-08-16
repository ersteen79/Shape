/**
 * A sphere defined by its radius.
 *
 *   surface area = 4 * PI * r^2
 *   volume       = (4/3) * PI * r^3
 */
public class Sphere extends Shape {

    private double radius;

    /**
     * Parameterized constructor.
     *
     * @param radius the radius of the sphere
     */
    public Sphere(double radius) {
        this.radius = radius;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    @Override
    public double surfaceArea() {
        return 4.0 * Math.PI * radius * radius;
    }

    @Override
    public double volume() {
        return (4.0 / 3.0) * Math.PI * Math.pow(radius, 3);
    }

    @Override
    public String toString() {
        return String.format(
                "Sphere (radius = %.2f)%n"
              + "   Surface Area: %.2f%n"
              + "   Volume:       %.2f",
                radius, surfaceArea(), volume());
    }
}
