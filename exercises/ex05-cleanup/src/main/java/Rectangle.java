/**
 * A rectangle with a width and a height
 */
public class Rectangle {
    private double width;
    private double height;

    /**
     * Construct rectangle
     * @param w rectangle's width
     * @param h rectangle's height
     */
    public Rectangle(double w, double h) {
        this.width = w;
        this.height = h;
    }
    
    /**
     * Calculates rectangle's area
     * @return the rectangle's area
     */
    public double area() {
        return width * height;
    }

    /**
     * scales the rectangle
     * @param factor scaling factor
     */
    public void scale(double factor) {
      width = width * factor;
      height = height * factor;
    }

    /**
     * Checks the area of the rectangle in comparison to another
     * @param other rectangle to compare
     * @return whether this rectangle is larger
     */
    public boolean isLargerThan(Rectangle other) {
        return area() > other.area();
    }
}
