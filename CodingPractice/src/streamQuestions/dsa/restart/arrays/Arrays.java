package streamQuestions.dsa.restart.arrays;

public class Arrays {
    public static void main(String[] args) {
        //    day 1
        int[] arr = {8, 1, 4, 2, 3, 6};
        int[] arr1 = new int[5];
        System.out.println("sum : " + sum(arr));

        System.out.println("sum 1 : " + sum1(arr));

        System.out.println("find : " + find(arr, 2));

        System.out.println("find largest : " + findLargest(arr));
        System.out.println("find second largest : " + secondLargest(arr));
        int[] consecutive1 = {0, 1, 1, 0, 1, 1, 1, 1, 0, 0, 1};
        System.out.println("max consecutive 1: " + maxConsecutive1(consecutive1));
    }

    public static int sum(int[] arr) {
        int sum = 0;
        for (int a : arr) {
            sum = sum + a;
        }
        return sum;
    }

    public static int sum1(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum = sum + arr[i];
        }
        return sum;
    }

    public static Boolean find(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (target == arr[i]) {
                return true;
            }
        }
        return false;
    }

    public static int findLargest(int[] arr) {
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
        }
        return max;
    }

    public static int secondLargest(int[] arr) {
        int max = arr[0];
        int secondLargest = 0;
        for (int i = 1; i < arr.length; i++) {
            if (max < arr[i]) {
                secondLargest = max;
                max = arr[i];
            } else if (max > arr[i] && secondLargest < arr[i]) {
                secondLargest = arr[i];
            }
        }
        return secondLargest;
    }

    public static int maxConsecutive1(int[] arr) {
        int c = 0, m = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 1) {
                c++;
                m = Math.max(m, c);
            } else {
                c = 0;
            }
        }
        return m;
    }
}
