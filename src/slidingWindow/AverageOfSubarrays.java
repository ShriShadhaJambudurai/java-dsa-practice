package slidingWindow;

public class AverageOfSubarrays {
	  public static void main(String[] args) {
		     int[] arr = {2, 4, 6, 8, 10};
		     int k = 3;
		     int previousSum = arr[0]+arr[1]+arr[2];
		     
		        int left = 0;
		        int right = 3;
		        for(int i = 0;i<arr.length-k+1;i++){
		            double average = (double) previousSum / k;
		            System.out.print(average + " ");
		              if (i < arr.length - k) {
		             int currentSum = previousSum - arr[left]+arr[right];
		            previousSum = currentSum;
		            
		            left++;
		            right++;
		              }
		        }
		    }

}
