package twopointers;

public class ValidPalindrome {
	
	public static void main(String[] args) {
		 String str = "A man, a plan, a canal: Panama";
		int left = 0;
		int right = str.length() - 1;
		boolean status = true;
		while(left<right) {
			
			if (!Character.isLetterOrDigit(str.charAt(left))) {
			    left++;
			    continue;
			}
			if (!Character.isLetterOrDigit(str.charAt(right))) {
			    right--;
			    continue;
			}
			char a = Character.toLowerCase(str.charAt(left));
			char b = Character.toLowerCase(str.charAt(right));
			if(a!=b) {
				status=false;
				break;
			}
			right--;
			left++;
		}
		if(!status) {
			System.out.print("Not a palindrome");
		}else {
			System.out.println("palindrome");
		}
	}


}
