package functionalInterfaces.liveUseCases.validator;

import java.util.concurrent.CompletableFuture;

public class ValidatorDemo
{
	static void main()
	{
		User validUser = new User("Alice", "alice@example.com", 25);
		User underageUser = new User("Bob", "bob@example.com", 15);

//		compose rules
		UserValidator registrationPipeline = UserValidator.isNameNotEmpty()
														  .and(UserValidator.isEmailValid())
														  .and(UserValidator.isAdult());

		IO.println(registrationPipeline.apply(validUser));

		IO.println(registrationPipeline.apply(underageUser));
	}
}