package prova.ex4;

public interface IValidator {
    ValidationResult validate(ValidationContext context);
    String getName();
    long getTimeoutMs();
}
