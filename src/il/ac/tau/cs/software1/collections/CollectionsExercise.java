package il.ac.tau.cs.software1.collections;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		// TODO: implement
		Map<Character, Integer> output = new HashMap<>();
		Map<Character, Map<String, Integer>> united = new HashMap<>();
		for (Map<Character,Set<String>> map : mapsList) 
		{
			for(Character c : map.keySet())
			{
				if(!united.containsKey(c))
				{
						united.put(c, new HashMap<String, Integer>());						
				}
				for(String s : map.get(c))
				{
					if(united.get(c).containsKey(s))
						united.get(c).put(s, Integer.valueOf(united.get(c).get(s) + 1));
					else
						united.get(c).put(s, Integer.valueOf(1));
				}
			}
		}

		for(Character c : united.keySet())
		{
			int max = 0;
			for(String s : united.get(c).keySet())
			{
				if(united.get(c).get(s) > max)
					max = united.get(c).get(s);
			}
			output.put(c, Integer.valueOf(max));
		}
		return output;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	private static class WeirdComparator implements Comparator<Integer>
	{
		private int p;

		public WeirdComparator(int p)
		{
			this.p = p;
		}

		@Override 
		public int compare(Integer d1, Integer d2)
		{
			double c1 = Math.cos(d1%p), c2 = Math.cos(d2%p);
			return Double.compare(c1, c2);
		}
	}

	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		// TODO: implement
		List<Integer> output = new ArrayList<>(lst);
		Collections.sort(output, new WeirdComparator(p));
		return output;
	}
}
