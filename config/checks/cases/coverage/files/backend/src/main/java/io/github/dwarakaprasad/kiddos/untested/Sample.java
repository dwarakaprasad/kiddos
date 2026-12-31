package io.github.dwarakaprasad.kiddos.untested;

/** Works out a price. */
public record Sample(int price) {

  /** Returns the price with tax and delivery, less a discount. */
  public int total(int tax, int delivery, int discount) {
    return price + tax + delivery - discount;
  }
}
