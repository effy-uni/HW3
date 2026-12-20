package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counter = new HashMap<>();
		for (Map<Character, Set<String>> map : mapsList) {
    		for (Character c : map.keySet()) {
				if (counter.containsKey(c) == false) {
    				counter.put(c, new HashMap<>());
				}
				for (String s : map.get(c)) {
					if (counter.get(c).containsKey(s) == false) {
						counter.get(c).put(s, 1);
					} 
					else {
						counter.get(c).put(s, counter.get(c).get(s) + 1);
					}
				}

    		}
		}
		Map<Character, Integer> result = new HashMap<>();
		for (Character c : counter.keySet()) {
			int max = 0;
			for (Integer count : counter.get(c).values()) {
    			max = Math.max(max, count);
			}
			result.put(c, max);
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);
		Comparator<Integer> comp = new Comparator<Integer>() {
			@Override
    		public int compare(Integer a, Integer b) {
				double x = Math.cos(a % p);
				double y = Math.cos(b % p);
        		return Double.compare(x, y);
    		}
		};
		Collections.sort(result, comp);		
		return result;
	}
}
