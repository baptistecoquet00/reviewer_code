package fr.esgi.cleancode.reviewercode.shared.domain;

public class DomainConflictException extends RuntimeException {
  public DomainConflictException(String message) {
    super(message);
  }
}
