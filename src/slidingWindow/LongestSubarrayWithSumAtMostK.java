package slidingWindow;

public class LongestSubarrayWithSumAtMostK {
	 public static void main(String[] args) {
	        int[] arr = {2,3,1,2,4,3};
	        int k =10;
	        int left = 0;
	        // int right = 0;
	        int sum = 0;
	        int maxLength = 0;
	       
	        for(int right = 0; right<arr.length;right++){
	           
	            sum = sum + arr[right];
	            
	            while(sum >k){
	                sum = sum - arr[left];
	                left++;
	            }
	            maxLength = Math.max(maxLength, right - left + 1);
	        }
	        System.out.print(maxLength);
	        
	    }

}
