package slidingWindow;

public class MaximumSumSubarray {
	public static void main(String[] args) {
	      int[] arr = {10, 20, 30, 40, 50, 60};
	        int windowSum=arr[0]+arr[1]+arr[2];
	        int max = windowSum;
	        int left = 0;
	        int right = 3;
	        for(int i =1;i<arr.length-2;i++){
	            int currentSum = windowSum-arr[left]+arr[right];
	            windowSum = currentSum;
	            left = left +1;
	            right = right +1;
	            if(currentSum>max){
	                max=currentSum;
	            }
	        }
	        System.out.println(max);
	    }

}
