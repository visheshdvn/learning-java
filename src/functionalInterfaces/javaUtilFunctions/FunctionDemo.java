package functionalInterfaces.javaUtilFunctions;

import java.util.function.Function;

/*
A Function takes an argument of type T and transforms it into a result of type R.
- Key Method: R apply(T t)
- Default Methods: andThen(), compose(), and static identity()


Common Specializations:
- BiFunction<T, R U,>: Takes two arguments and returns a result: (t, u) -> r.
- UnaryOperator<T>: Subtype of Function<T, T> where argument and return types are identical.
- BinaryOperator<T>: Subtype of BiFunction<T, T T,> where two inputs and output share the same type.
- Primitive variants: ToIntFunction<T>, IntToDoubleFunction, etc.
 */
public class FunctionDemo {
	static void main()
	{
		Function<String, Integer> stringLength = String::length;
		Function<Integer, Integer> multiplyBy2 = n -> n*2;

//		chaining functions
		Function<String, Integer> lenTimesTwo = stringLength.andThen(multiplyBy2);

		IO.println(lenTimesTwo.apply("JavaScript"));
	}
}
