/**
 * Represents a rectangle with a width and height.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * Constructs a rectangle with the specified dimensions.
   *
   * @param width the width of the rectangle
   * @param height the height of the rectangle
   */
  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  /**
   * Calculates the area of the rectangle.
   *
   * @return the area of the rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle by multiplying its dimensions by a factor.
   *
   * @param factor the scaling factor
   */
  public void scale(double factor) {
    width *= factor;
    height *= factor;
  }

  /**
   * Determines whether this rectangle has a larger area than another.
   *
   * @param other the rectangle to compare with
   * @return true if this rectangle has a larger area
   */
  public boolean isLargerThan(Rectangle other) {
    return area() > other.area();
  }
}