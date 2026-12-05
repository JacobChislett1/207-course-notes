/**
 * Exercise — checkstyle.
 */
public class Rectangle {
  private double width;
  private double height;

  /**
   * A constructor for the Rectangle class.
   *
   * @param w the width
   * @param h the height
   */
  public Rectangle(double w, double h) {
    this.width = w;
    this.height = h;
  }

  /**
   * Calculate and return the area of this rectangle.
   *
   * @return the area of this rectangle
   */
  public double area() {
    return width * height;
  }

  /**
   * Scales the rectangle.
   *
   * @param factor the scaling factor
   */
  public void scale(double factor) {
    width = width * factor;
    height = height * factor;
  }

  /**
   * Compares the size of this rectangle to a given one.
   *
   * @param other The other rectangle
   * @return whether this rectangle is larger than the given rectanlge.
   */
  public boolean isLargerThan(Rectangle other) {
    if (area() > other.area()) {
      return true;
    } else {
      return false;
    }
  }
}
