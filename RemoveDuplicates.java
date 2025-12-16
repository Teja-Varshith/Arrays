import java.util.Arrays;

public class RemoveDuplicates {
    public static void main(String[] args) {
        int arr[] = {1,1,1,1,1,3,3,3,3,4,4,4};
        System.out.println(Arrays.toString(removeDuplicates(arr)));
    }

    public static int[] removeDuplicates(int arr[]){
        int idx = 0;
        for(int i = 1 ; i < arr.length;i++){
            if(arr[i] != arr[idx]){
                idx++;
                arr[idx] = arr[i];
            }
        }
        return arr;
    }
}
