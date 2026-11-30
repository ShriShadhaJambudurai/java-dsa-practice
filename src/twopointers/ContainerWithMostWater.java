package twopointers;

public class ContainerWithMostWater {
	 public static void main(String[] args) {
         int[] arr = {1, 8, 6, 2, 5};
          int start = 0;
        int end = arr.length-1;
        int maximum = 0;
        int a = 0;
        int b =0;
        while(start<end){
      int width = end-start;
            int height = Math.min(arr[start],arr[end]);
            int area = width * height;
            if(area>maximum){
                maximum = area;
                a = arr[start];
                b=arr[end];
            }
            if(arr[start]<arr[end]){
                start++;
            }else{
                end--;
            }
        }
        System.out.print( a + " , " + b);
        
    }

}
