package functionalInterfaces.liveUseCases.validator;

public sealed interface ValidationResult
{
	record Valid() implements ValidationResult {}

	record Invalid(String result) implements ValidationResult {}

	default boolean isValid() {
		return this instanceof Valid;
	}
}
