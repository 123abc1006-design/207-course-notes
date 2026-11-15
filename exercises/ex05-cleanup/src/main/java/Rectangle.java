/**
 * Represent there is a rectangle with a width and length.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Create a Rectangle.
   *
   * @param w with width
   * @param h with height
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Calculate the area of rectangle.
   *
   * @return value of area
   */
  public double area() {
    return width * height;
  }

  /**
   * scales the rectangle.
   *
   * @param factor the scaling factor
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Compare with two rectangles' area.
   *
   * @param other is the another rectangle
   * @return True if this rectangle area is bigger
   */
  public boolean isLargerThan(Rectangle other) {
    return (area() > other.area());
  }
}
