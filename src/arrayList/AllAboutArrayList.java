package arrayList;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class AllAboutArrayList {

	public static void main(String[] args) {

		// All Way to create ArrayList.......................

		/*
		 * In that list we can add any type of object bcz in that no any specific
		 * generic is defined
		 */
//		ArrayList list = new ArrayList();
//		list.add(1);
//		list.add("Prabhakar");
//		list.add('P');
//		list.add(2.45);
//		list.add(2344567);
//		
//		System.out.println(list);

		// ****************************************************************************************************

		/*
		 * In that list we can Only add integer value if we try to add apart from
		 * integer then compile time error will get
		 */

//		ArrayList<Integer> intList = new ArrayList<Integer>();
//		intList.add(1);
//		intList.add(2);
//		// intList.add("Prabhakar"); // that is wrong
//		System.out.println(intList);

		// ****************************************************************************************************

		/*
		 * In that list we can Only add String value if we try to add apart from String
		 * then compile time error will get
		 */

//		ArrayList<String> stringList = new ArrayList<String>();
//		stringList.add("Prabhakar");
//		stringList.add("Amit");
//		//stringList.add(12); //that is not allowed bcz list is decleared as String 
//		
//		System.out.println(stringList;

		// ****************************************************************************************************

		/*
		 * Now will create list and perform Operation on the List...........
		 */

//		List<String> list = new ArrayList<String>();
//		list.add("A");                         // adds element "A" to the list
//		list.add("B");                         // adds element "B" to the list
//		list.add("C");                         // adds element "C" to the list
//		list.add("D");                         // adds element "D" to the list
//		System.out.println("Original List :- " + list); // prints the entire list
//
//		list.contains("D");                    // checks if "D" is present in the list
//		list.remove(1);                        // removes element at index 1 ("B")
//		list.remove(0);                        // removes element at index 0 ("A")
//		list.clear();                          // removes all elements from the list
//		list.get(1);                           // returns element at index 1
//		list.add(2, "E");                      // inserts "E" at index 2 (shifts existing elements right)
//		list.equals(list1);                    // compares this list with another list (list1) for equality
//		list.subList(1, 3);                    // returns a view of portion of the list from index 1 to 2
//		list.size();                           // returns the number of elements in the list
//		list.set(2, "E");                      // replaces element at index 2 with "E"
//		list.remove(0);                        // removes element at index 0
//		list.lastIndexOf(list);                // returns last index of given object in list (-1 if not found)
//		list.indexOf(list);                    // returns first index of given object in list (-1 if not found)

		
		// ****************************************************************************************************
		/*
		 * Immutable Lists
         * Once created, elements cannot be added, removed, or updated.
		 */
//		List<String> mutableList  = new ArrayList<String>();
//		mutableList .add("A");
//		mutableList .add("B");
//		
//		List<String> imutableList  = Collections.unmodifiableList(mutableList);
//		imutableList.add("C");
		
		/*
		 * Using List.of() (Java 9+)
		 */
		
		// ****************************************************************************************************

		// List<String> immutableList = List.of("A", "B", "C");
		// immutableList.set(0, "X"); // UnsupportedOperationException

		
		/*
		 * Using Arrays.asList()
         * Special case: Fixed-size list → you can update elements but cannot add/remove.
		 */
		
//		List<String> fixedList = Arrays.asList("A","B","C","D");
//		fixedList.set(2, "E");
//		
//		fixedList.remove(0);  // ❌ UnsupportedOperationException
		
		
		// ****************************************************************************************************
		
		/*
		 * Using Stream collectors
		 */
		
//		List<String> immutableList = Stream.of("A", "B", "C")
//                .collect(Collectors.toUnmodifiableList());
	

}}