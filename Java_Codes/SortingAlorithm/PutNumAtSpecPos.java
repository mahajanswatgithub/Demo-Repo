package SortingAlorithm;

import java.util.ArrayList;
import java.util.Arrays;

public class PutNumAtSpecPos {
    public static void main(String[] args) {
	    Integer A[] = {1,2,3,4,6};
		ArrayList<Integer> ls = new ArrayList<>(Arrays.asList(A));
	    int n = 5;
	    int pos=3;

	  // ArrayList<Integer> ls = new ArrayList<>(Arrays.asList(Arrays.stream(A).boxed().toArray(Integer[]::new)));
	    ls.add(pos,n);
		System.out.println(ls);
	}
}
