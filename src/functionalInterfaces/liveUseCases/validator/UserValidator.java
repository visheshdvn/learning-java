package functionalInterfaces.liveUseCases.validator;

import java.util.function.Function;

@FunctionalInterface
public interface UserValidator extends Function<User, ValidationResult>
{
	static UserValidator isEmailValid() {
		return user -> user.email() != null && user.email().contains("@")
				? new ValidationResult.Valid()
				: new ValidationResult.Invalid("Invalid email format");

//		return new UserValidator() {
//			@Override
//			public ValidationResult apply(User user)
//			{
//				if(user.email() != null && user.email().contains("@")) {
//					return new ValidationResult.Valid();
//				}
//
//				return new ValidationResult.Invalid("Invalid email format");
//			}
//		};
	}

	// Primitive validator: Age checks
	static UserValidator isAdult() {
		return user -> user.age() >= 18
				? new ValidationResult.Valid()
				: new ValidationResult.Invalid("User must be at least 18 years old");
	}

	// Primitive validator: Name checks
	static UserValidator isNameNotEmpty() {
		return user -> user.name() != null && !user.name().isBlank()
				? new ValidationResult.Valid()
				: new ValidationResult.Invalid("Name cannot be empty");
	}

	default UserValidator and(UserValidator other)
	{
		return user -> {
			ValidationResult result = this.apply(user);
			return result.isValid() ? other.apply(user) : result;
		};
	}

	// Combinator method: 'OR'
	default UserValidator or(UserValidator other) {
		return user -> {
			ValidationResult result = this.apply(user);
			return result.isValid() ? result : other.apply(user);
		};
	}
}
