/**
 * A right circular cone defined by radius and height.
 *
 *   slant height  l = sqrt(r^2 + h^2)
 *   surface area    = PI * r^2 + PI * r * l        (base + lateral)
 *   volume          = (1/3) * PI * r^2 * h
 */
public class Cone extends Shape {

    private double radius;
    private double height;

    /**
     * Parameterized constructor.
     *
     * @param radius the radius of the circular base
     * @param height the perpendicular height of the cone
     */
    public Cone(double radius, double height) {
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

    /**
     * @return the slant height of the cone
     */
    public double slantHeight() {
        return Math.sqrt((radius * radius) + (height * height));
    }

    @Override
    public double surfaceArea() {
        return (Math.PI * radius * radius)
             + (Math.PI * radius * slantHeight());
    }

    @Override
    public double volume() {
        return (1.0 / 3.0) * Math.PI * radius * radius * height;
    }

    @Override
    public String toString() {
        return String.format(
                "Cone (radius = %.2f, height = %.2f)%n"
              + "   Surface Area: %.2f%n"
              + "   Volume:       %.2f",
                radius, height, surfaceArea(), volume());
    }
}
