package functionalInterfaces.javaUtilFunctions;

import java.util.function.Predicate;

/*
A Predicate takes an object of type T and evaluates a boolean condition.
- Key Method: boolean test(T t)
- Default Methods: and(), or(), negate()
 */
public class PredicateDemo
{
	static void main()
	{
		Predicate<String> isLongerThan5 = s -> s.length() > 5;
		Predicate<String> startsWithJ = s -> s.startsWith("J");

		IO.println(isLongerThan5.test("Java"));
		IO.println(isLongerThan5.test("JavaScript"));

//		combining predicates with default methods
		Predicate<String> combined = isLongerThan5.and(startsWithJ);
		IO.println(combined.test("JavaScript"));
		IO.println(combined.test("Python"));
	}
}
