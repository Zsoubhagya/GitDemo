package class1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestJava {

	// @Test
	public void regular() {
		ArrayList<String> names = new ArrayList<>();
		names.add("Soubhagya");
		names.add("Swarna");
		names.add("Padma");
		names.add("Dibakar");
		names.add("Manorama");
		names.add("Sarat");

		int count = 0;
		for (int i = 0; i < names.size(); i++) {
			String actual = names.get(i);
			if (actual.startsWith("S")) {
				count++;
			}
		}
		System.out.println("Count (Regular): " + count);
	}

	// @Test
	public void streamFilter() {
		ArrayList<String> names = new ArrayList<>();
		names.add("Soubhagya");
		names.add("Swarna");
		names.add("Padma");
		names.add("Dibakar");
		names.add("Manorama");
		names.add("Sarat");

		long c = names.stream().filter(a -> a.toLowerCase().startsWith("s")).count();
		System.out.println("Count (Stream with filter): " + c);

		long d = Stream.of("Soubhagya", "Swarna", "Padma", "Dibakar", "Manorama", "Sarat")
				.filter(a -> a.toLowerCase().startsWith("S")).count();
		System.out.println("Count (Stream.of filter): " + d);
	}

	@Test
	public void streamMap() {
		ArrayList<String> names = new ArrayList<>();
		names.add("Selenium");
		names.add("Java");
		names.add("Python");

		// Print names which have last letter as "a", converted to uppercase
		//Stream.of("Soubhagya", "Swarna", "Padma", "Dibakar", "Manorama", "Sarat").filter(a -> a.endsWith("a"))
				//.map(String::toUpperCase).forEach(System.out::println);

		// print names which have first letter as S with uppercase and sorted

		List<String> names1 = Arrays.asList("Soubhagya", "Swarna", "Padma", "Dibakar", "Manorama", "Sarat");
		names1.stream().filter(a -> a.startsWith("S")).sorted().map(a -> a.toUpperCase())
				.forEach(a -> System.out.println(a));
		// Merging 2 different lists

		Stream<String> newStream = Stream.concat(names.stream(), names1.stream());
		// newStream.sorted().forEach(s->System.out.println(s));
		boolean flag = newStream.anyMatch(s -> s.equalsIgnoreCase("Manorama"));
		System.out.println(flag);
		Assert.assertTrue(flag);

	}

	//@Test
	public void streamCollect() {
		List<String> ls = Stream.of("Soubhagya", "Swarna", "Padma", "Dibakar", "Manorama", "Sarat")
				.filter(a -> a.endsWith("a")).map(a -> a.toUpperCase()).collect(Collectors.toList());
		System.out.println(ls.get(0));
		
		//
		
		List<Integer>values=Arrays.asList(7,0,7,7,3,5,4,5,3,0);
		//Print unique number from this array
		//sort the way
		//values.stream().distinct().forEach(s->System.out.println(s));
		List<Integer> li=values.stream().distinct().collect(Collectors.toList());
		System.out.println(li.get(2));

	}

}