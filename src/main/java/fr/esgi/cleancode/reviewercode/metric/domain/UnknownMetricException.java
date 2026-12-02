package fr.esgi.cleancode.reviewercode.metric.domain;

public class UnknownMetricException extends RuntimeException {
  public UnknownMetricException(String message) {
    super(message);
  }
}
