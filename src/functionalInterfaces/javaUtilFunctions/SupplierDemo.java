package functionalInterfaces.javaUtilFunctions;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.function.Supplier;

/*
A Supplier takes no parameters and produces an instance of type T. It is widely used for lazy
initialization, caching, and default fallbacks.
- Key Method: T get()
 */
public class SupplierDemo
{
	static void main(String[] args) {
		Supplier<LocalDateTime> currentTimeSupplier = LocalDateTime::now;

		System.out.println(currentTimeSupplier.get());

		// Typical usage: lazy evaluation in Optional
		String fallback = null;
		String result = Optional.ofNullable(fallback)
								.orElseGet(() -> "Default Computed Value: " + System.currentTimeMillis());
		System.out.println(result);
	}
}
