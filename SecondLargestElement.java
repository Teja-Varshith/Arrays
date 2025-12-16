import java.util.*;

class SecondLargestElement {
    public static void main(String[] args) {
        int[] arr = {1,2,5,3};

        // System.out.println(find2nd(arr)); // 2-Traversal

        System.out.println(find2ndO(arr));
        
    }

    public static int find2ndO(int[] arr){
        int m1 = Integer.MIN_VALUE;
        int m2 = Integer.MIN_VALUE;

        for(int i = 0; i < arr.length; i++){
            if(arr[i] > m1){
                m2 = m1;
                m1 = arr[i];
            }
            else if(arr[i] > m2){
                m2 = arr[i];
            }
        }
        return m2;
    }

    public static int find2nd(int[] arr){
        int m1 = Integer.MIN_VALUE;
        for(int i = 0 ; i < arr.length; i++){
            if(arr[i] > m1){
                m1 = arr[i];
            }
        }

        int m2 = Integer.MIN_VALUE;
        for(int i = 0 ; i < arr.length; i++){
             if(arr[i] > m2 && arr[i] != m1){
                m2 = arr[i];
            }
        }

       return m2;
    }
}