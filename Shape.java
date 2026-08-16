/**
 * Abstract base class for all three-dimensional shapes.
 * Every concrete subclass must be able to report its
 * surface area and its volume.
 */
public abstract class Shape {

    /**
     * @return the total surface area of the shape
     */
    public abstract double surfaceArea();

    /**
     * @return the volume enclosed by the shape
     */
    public abstract double volume();
}
