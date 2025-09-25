package JSONDemo;

import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class PracticeQuestions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		mergetTwoSortedArrays();
		reverseAnArrayInGroups();

	}

	private static void reverseAnArrayInGroups() {
		// TODO Auto-generated method stub
		int[] arr = {1,2,3,4,5,6,7,8,9};
		int k = 3;
		for(int i=0;i<arr.length;i=i+k) {
			int l = i;
			System.out.println(l);
			int r = Math.min(i+k-1, arr.length-1);
			System.out.println(r);
			while(l<r) {
				int temp = arr[l];
				arr[l] = arr[r];
				arr[r] = temp;
				l++;
				r--;
			}
		}
		System.out.println(Arrays.toString(arr));
		
	}

	private static void mergetTwoSortedArrays() {
		// TODO Auto-generated method stub
		int[] arr = {2,4,1,3,5};
		int[] arr2 = {7,8,6,9,10};
		
		int[] res = IntStream.concat(Arrays.stream(arr), Arrays.stream(arr2)).sorted().toArray();
		System.out.println(Arrays.toString(res));
		
	}

}
