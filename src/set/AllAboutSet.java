package set;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

import javax.swing.text.html.HTMLDocument.Iterator;

public class AllAboutSet {

	public static void main(String[] args) {
		
		/*
		 * Set Declaration this set can take any type of element bcz no specifc generic is defined...
		 */
//		Set set = new HashSet<>();
//		
//		set.add("A");
//		set.add('B');
//		set.add(1);
//		set.add(2.34);
//		set.add(2345676543l);
//		set.add(null);
//		//set.add(null); duplicate null is not allowed in set
//		System.out.println(set);
		
		
		/*
		 * Declare Set with Generics like Integer, String, or any Object
		 * Perform all Set Operations
		 */

//		Set<Integer> intSet = new HashSet<Integer>();
//
//		intSet.add(1);                     // adds element 1 to the set
//		intSet.add(2);                     // adds element 2 to the set
//		intSet.add(2);                     // duplicate value, will be ignored
//		intSet.add(3);                     // adds element 3
//		System.out.println("Original Set: " + intSet); // prints set (unordered)

		// ===== Common Operations =====
//		intSet.contains(2);                // checks if element 2 is present
//		intSet.remove(1);                  // removes element "1" from set
//		intSet.isEmpty();                  // checks if set is empty
//		intSet.size();                     // returns number of elements in set
//		intSet.clear();                    // removes all elements from set

		// ===== Iteration Options =====
//		for(Integer num : intSet) {        // enhanced for loop
//		    System.out.println(num);
//		}
//
//		Iterator<> itr = intSet.iterator();  // using iterator
//		while(itr.hasNext()) {
//		    System.out.println(itr.next());
//		}

		// ===== Bulk Operations =====
//		Set<Integer> anotherSet = new HashSet<>();
//		anotherSet.add(3);
//		anotherSet.add(4);
//
//		intSet.addAll(anotherSet);         // union → adds all elements from another set
//		intSet.retainAll(anotherSet);      // intersection → keeps only common elements
//		intSet.removeAll(anotherSet);      // difference → removes elements that exist in another set
//		intSet.containsAll(anotherSet);    // checks if all elements of another set are present
//
//		System.out.println("Final Set: " + intSet);
// 
		
		/*
		 * Create Set as final there is diffrent way to create set as final
		 * 1. Using Collections.unmodifiableSet()
		 */
		
//		Set<String> mutableSet = new HashSet<>();
//		mutableSet.add("A");
//		mutableSet.add("B");
//
//		Set<String> finalSet1 = Collections.unmodifiableSet(mutableSet); 
//		// finalSet1.add("C"); // ❌ UnsupportedOperationException

		
		//Using 2. Using Set.of() (Java 9+)......................................
		
		//Set<String> finalSet2 = Set.of("A", "B", "C"); 
		// finalSet2.add("D"); // ❌ UnsupportedOperationException

		
		//Using 3. Using Stream Collector (Java 10+)
//		Set<String> finalSet3 = Stream.of("A", "B", "C")
//                .collect(Collectors.toUnmodifiableSet());
//             //finalSet3.add("D"); // ❌ UnsupportedOperationException

	}
}
