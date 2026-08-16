/**
 * Driver class. Creates one Sphere, one Cylinder and one Cone,
 * stores them polymorphically in an array of Shape, then loops
 * through the array printing each object via its toString method.
 */
public class ShapeArray {

    public static void main(String[] args) {

        Sphere sphere     = new Sphere(3.0);
        Cylinder cylinder = new Cylinder(2.0, 5.0);
        Cone cone         = new Cone(2.0, 6.0);

        // An array of the abstract type can hold any subclass object.
        Shape[] shapeArray = { sphere, cylinder, cone };

        System.out.println("===== Shape Report =====");
        for (Shape shape : shapeArray) {
            System.out.println(shape.toString());
            System.out.println();
        }
    }
}
