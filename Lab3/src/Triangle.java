/**
 * Lớp Triangle biểu diễn một tam giác với độ dài 3 cạnh.
 */
public class Triangle {

  /** Độ dài cạnh thứ nhất. */
  private final double sideA;
  /** Độ dài cạnh thứ hai. */
  private final double sideB;
  /** Độ dài cạnh thứ ba. */
  private final double sideC;

  /**
   * Khởi tạo tam giác với độ dài 3 cạnh.
   *
   * @param canhA độ dài cạnh thứ nhất
   * @param canhB độ dài cạnh thứ hai
   * @param canhC độ dài cạnh thứ ba
   */
  public Triangle(final double canhA, final double canhB, final double canhC) {
    this.sideA = canhA;
    this.sideB = canhB;
    this.sideC = canhC;
  }

  /**
   * Kiểm tra 3 cạnh có tạo thành tam giác hay không và đó là loại tam giác nào.
   *
   * @return -1 nếu không phải tam giác, 0 nếu là tam giác thường,
   *     1 nếu là tam giác cân, 2 nếu là tam giác đều
   */
  public int isTriangle() {
    final int result;
    if ((sideA + sideB <= sideC) || (sideA + sideC <= sideB) || (sideB + sideC <= sideA)) {
      result = -1;
    } else if (sideA == sideB && sideB == sideC) {
      result = 2;
    } else if (sideA == sideB || sideA == sideC || sideB == sideC) {
      result = 1;
    } else {
      result = 0;
    }
    return result;
  }
}
