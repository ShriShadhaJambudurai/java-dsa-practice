package slidingWindow;

import java.util.HashSet;

public class LongestSubstringWithoutRepeatingCharacters {
	public static void main(String[] args) {
		String s = "abcabcbb";
		int left = 0;
		int maxLength = 0;
		HashSet<Character> str = new HashSet<>();
		for (int right = 0; right < s.length(); right++) {

			char ch = s.charAt(right);
			while (str.contains(ch)) {
				str.remove(s.charAt(left));

				left++;

			}
			str.add(ch);
			maxLength = Math.max(maxLength, right - left + 1);
		}
		System.out.print(maxLength);

	}

}
