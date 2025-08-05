public class LinearSearchExample {
    public static void main(String[] args) {
        int[] num = {10, 25, 30, 45, 50};
        int key = 30;  // Element to be searched

        int result = linearSearch(num, key);

        if (result == -1) {
            System.out.println("Element not found.");
        } else {
            System.out.println("Element found at index: " + result);
        }
    }

    public static int linearSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i; 
            }
        }
        return -1;  
    }
}
