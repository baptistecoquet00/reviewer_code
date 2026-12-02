package fr.esgi.cleancode.reviewercode.shared.domain;

public class DomainNotFoundException extends RuntimeException {
  public DomainNotFoundException(String message) {
    super(message);
  }
}
