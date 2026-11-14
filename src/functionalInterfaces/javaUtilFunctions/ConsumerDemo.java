package functionalInterfaces.javaUtilFunctions;

import java.util.List;
import java.util.function.Consumer;

/*
A Consumer accepts an argument and performs an operation without returning a value (e.g., printing, saving, mutating an external state).
- Key Method: void accept(T t)
- Default Methods: andThen()
 */
public class ConsumerDemo
{
	static void main(String[] args) {
		Consumer<String> printer = message -> System.out.println("Processing: " + message);
		Consumer<String> upperPrinter = message -> System.out.println("Uppercase: " + message.toUpperCase());

		// Chaining consumers
		Consumer<String> pipeline = printer.andThen(upperPrinter);

		List<String> items = List.of("apple", "banana");
		items.forEach(pipeline);
	}
}
