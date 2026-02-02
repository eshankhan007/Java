//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

//        arr = 6, 7, 1, 2, 3, 4, 5,
//        arr = 50, 60, 10, 25, 36, 37, 40,
//
//        2 :: 3
//        5 :: 6

        int arr[] = new int[]{6, 7, 1, 2, 3, 4, 5};
//        1 :: 0 +2
//        2 :: 1 +2 :: 3
//        3 :: 2 +2

int key = 2 ;
//        Binary Search

        System.out.println(search(arr, 5));




    }

   public static  int search(int arr[], int key){
        int left = 0, right = arr.length - 1;

        while( left <= right ) {

            int mid = left + ( right - left ) / 2;
            if(arr[mid] == key){
                return mid;
            }

            if(arr[left] <= arr[mid] ){  // left half
                if( key >= arr[left] && key < arr[mid] ){
                    right = mid - 1;
                }else{
                    left = mid + 1;
                }
            }else{ // right
                if(key > arr[mid] && key < arr[right]){
                    left = mid + 1;
                }else {
                    right = mid - 1;
                }
            }
        }
       return -1;
        }

}


















