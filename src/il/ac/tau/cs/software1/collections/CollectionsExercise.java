package il.ac.tau.cs.software1.collections;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * 
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> helperMap = new HashMap<>();
		for (Map<Character, Set<String>> dict : mapsList) {
			for (Character key : dict.keySet()) {
				if (!helperMap.containsKey(key)) {
					helperMap.put(key, new HashMap<>());
				}
				for (String value : dict.get(key)) {
					Map<String, Integer> innerMap = helperMap.get(key);
					innerMap.put(value, innerMap.getOrDefault(value, 0) + 1);
				}
			}
		}
		Map<Character, Integer> result = new HashMap<>();
		for (Character key : helperMap.keySet()) {
			Map<String, Integer> innerMap = helperMap.get(key);
			int maxCount = 0;
			for (Integer count : innerMap.values()) {
				if (count > maxCount) {
					maxCount = count;
				}
			}
			result.put(key, maxCount);
		}
		return result;
	}

	/*
	 * @pre: p is a prime number
	 * 
	 * @pre: the numbers in lst are not negative
	 * 
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> result = new ArrayList<>(lst);
		Collections.sort(result, new Comparator<Integer>() {
			@Override
			public int compare(Integer a, Integer b) {
				double aMod = Math.cos(a % p);
				double bMod = Math.cos(b % p);
				return Double.compare(aMod, bMod);
			}
		});
		return result;
	}
}
