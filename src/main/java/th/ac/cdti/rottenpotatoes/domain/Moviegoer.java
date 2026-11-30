package th.ac.cdti.rottenpotatoes.domain;

import java.util.Objects;

/** A person who uses Rotten Potatoes, known by name and email. */
public record Moviegoer(String name, String email) {

  /** Rejects a blank name or an email without @. */
  public Moviegoer {
    Objects.requireNonNull(name, "name");
    Objects.requireNonNull(email, "email");
    if (name.isBlank()) {
      throw new IllegalArgumentException("name must not be blank");
    }
    if (!email.contains("@")) {
      throw new IllegalArgumentException("email must contain @");
    }
  }
}
