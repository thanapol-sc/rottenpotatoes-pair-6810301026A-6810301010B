package th.ac.cdti.rottenpotatoes.domain;

/** Film ratings, each with the label printed on the poster. */
public enum Rating {
  G("G"), PG("PG"), PG13("PG-13"), R("R"), NC17("NC-17");

  private final String label;

  Rating(String label) {
    this.label = label;
  }

  /** Returns the label printed on the poster, such as PG-13. */
  public String label() {
    return label;
  }

  /** Returns the rating whose poster label is the given text, or throws if none matches. */
  public static Rating fromLabel(String label) {
    for (Rating r : values()) {
      if (r.label.equals(label)) {
        return r;
      }
    }
    throw new IllegalArgumentException("unknown rating: " + label);
  }
}
