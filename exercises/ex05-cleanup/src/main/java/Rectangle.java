/**
 * A rectangle whose width and height can be scaled together.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Creates a rectangle with the given dimensions.
   *
   * @param width  the initial width
   * @param height the initial height
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Returns the area of this rectangle.
   *
   * @return the product of the width and height
   */
  public double area() {
    return width * height;
  }

  /**
   * Multiplies both dimensions by the given factor.
   *
   * @param factor the multiplier to apply to the width and height
   */
  public void scale(double factor) {
    width *= factor;
    height *= factor;
  }

  /**
   * Checks whether this rectangle has a larger area than another rectangle.
   *
   * @param other the rectangle to compare with
   * @return whether this rectangle has strictly greater area
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}