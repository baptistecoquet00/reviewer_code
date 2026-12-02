package fr.esgi.cleancode.reviewercode.shared.domain;

public class DomainValidationException extends RuntimeException {
  public DomainValidationException(String message) {
    super(message);
  }
}
