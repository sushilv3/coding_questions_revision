package streamQuestions.dsa.restart.arrays;

import java.util.*;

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
        int[] buyAndSellArray = {7, 1, 5, 3, 6, 4};

        System.out.println("max profit : " + findMaxProfit(buyAndSellArray));
        int[] out = reverseArrayBF(arr);
        System.out.println("reverseArrayBF :" + java.util.Arrays.toString(out));
        int[] reverseArrInput = {1, 2, 3, 4, 5};
        reverseArrayOpt(reverseArrInput);
        System.out.println("reverse arrays :" + java.util.Arrays.toString(reverseArrInput));
        int[] moveZeroArr = {1, 0, 3, 0, 5, 0};
        moveZero(moveZeroArr);
        System.out.println("move all zeros  : " + java.util.Arrays.toString(moveZeroArr));
        int[] rightRotationArray = {1, 2, 3, 4, 5, 6};
        int[] leftRotationArray = {1, 2, 3, 4, 5, 6};
        rightArrayRotation(rightRotationArray, 2);
        leftArrayRotation(leftRotationArray, 2);
        System.out.println("right rotation k=2  " + java.util.Arrays.toString(rightRotationArray));
        System.out.println("left rotation k=2  " + java.util.Arrays.toString(leftRotationArray));
        int[] containsDuplicate = {1, 2, 3, 4, 5, 6, 6};
        System.out.println("check duplicate : " + containsDuplicate(containsDuplicate));
        int[] twoSum = {2, 7, 11, 15, 6};
        System.out.println("two sum using map : " + java.util.Arrays.toString(twoSum(twoSum, 21)));
        System.out.println("two sum using twoSumWithTwoPointer : " + java.util.Arrays.toString(twoSumWithTwoPointer(twoSum, 21)));
        int[] threeSum = {-4, -1, -1, 0, 1, 2};
        System.out.println("three sum  : " + threeSum(threeSum));

        int[] duplicateZero = {1, 0, 2, 3, 0, 4, 5, 0};
        duplicateZero(duplicateZero);
        System.out.println("duplicate zero : " + java.util.Arrays.toString(duplicateZero));


        int[] containsMostWater = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println("most contains water : " + containsMostWater(containsMostWater));

        int[] trappingRain = {0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1};

        System.out.println("trapping rain : " + trappingRain(trappingRain));
        int[] sortColors = {2, 0, 2, 1, 1, 0};
        sortColors(sortColors);
        System.out.println("sort color  : " + java.util.Arrays.toString(sortColors));
        int[] removeDuplicate = {0, 0, 1, 1, 1, 1, 2, 3, 3};
        System.out.println("remove duplicate : " + removeDuplicate(removeDuplicate));

        int[] maxSubAvg = {1, 12, -5, -6, 50, 3};
        System.out.println("max Sub Array Avg : " + maxSubArrayAvg(maxSubAvg, 4));

        int[] maxSubAvgOpt = {1, 12, -5, -6, 50, 3};
        System.out.println("max Sub Array Avg : " + maxSubArrayAvgOpt(maxSubAvgOpt, 4));

        String longestSubString = "abcabcbb";
        System.out.println("longest sub String : "+ longestSubString(longestSubString));
        String palindrome = "a man  a plan, a canal: panama";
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

    public static int findMaxProfit(int[] arr) {
        if (arr.length < 2) {
            return 0;
        }
        int minPrice = arr[0], maxProfit = 0; //minPrice = 7 max profit 0
        for (int i = 1; i < arr.length; i++) {
            maxProfit = Math.max(maxProfit, arr[i] - minPrice);
            minPrice = Math.min(minPrice, arr[i]);

        }
        return maxProfit;
    }

    public static int[] reverseArrayBF(int[] arr) {
        int[] resvesreArr = new int[arr.length];
        for (int i = arr.length - 1; i >= 0; i--) {
            resvesreArr[arr.length - 1 - i] = arr[i];
        }
        return resvesreArr;
    }

    public static void reverseArrayOpt(int[] arr) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            swap(left, right, arr);
            left++;
            right--;
        }

    }

    public static void swap(int left, int right, int[] arr) {
        int temp = arr[left];
        arr[left] = arr[right];
        arr[right] = temp;
    }

    public static void moveZero(int[] arr) {
        int count = 0;
//move all non zero to the front
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0) {
                arr[count] = arr[i];
                count++;
            }
        }
        //fill the rest with zero
        while (count < arr.length) {
            arr[count] = 0;
            count++;
        }

    }

    public static void rightArrayRotation(int[] arr, int k) {
        int n = arr.length;
        k = k % n;
        reverse(arr, 0, n - 1);//reverse entire array
        reverse(arr, 0, k - 1);//reverse first k element
        reverse(arr, k, n - 1);//reverse remaining n-k t element
    }

    public static void leftArrayRotation(int[] arr, int k) {
        int n = arr.length;
        k = k % n;
        reverse(arr, 0, k - 1);//reverse first k element
        reverse(arr, k, n - 1);//reverse remaining n-k t element
        reverse(arr, 0, n - 1);//reverse entire array
    }

    public static void reverse(int[] arr, int left, int right) {
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++;
            right--;
        }
    }

    public static boolean containsDuplicate(int[] arr) {
        Set<Integer> integerSet = new HashSet<>();
        for (Integer element : arr) {
            if (!integerSet.add(element)) return true;
        }
        return false;
    }

    public static int[] twoSum(int[] arr, int target) {
//
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < arr.length; i++) {
            int diff = target - arr[i];
            if (map.containsKey(diff)) {
                return new int[]{map.get(diff), i};
            }
            map.put(arr[i], i);
        }
        return new int[0];
    }

    //it apply on sorted array
    public static int[] twoSumWithTwoPointer(int[] arr, int target) {
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int sum = arr[left] + arr[right];
            if (sum == target) {
//                return new int[]{left, right};// return index
                return new int[]{arr[left], arr[right]};// return value

            } else if (sum < target) {
                left++;
            } else {
                right--;
            }
        }
        return new int[0];
    }

    public static List<List<Integer>> threeSum(int[] nums) {
        java.util.Arrays.sort(nums);//sort array
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < nums.length; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            int left = i + 1, right = nums.length - 1;
            while (left < right) {
                int sum = nums[i] + nums[left] + nums[right];
                if (sum > 0) {
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    result.add(java.util.Arrays.asList(nums[i], nums[left], nums[right]));
                    left++;
                    right--;
                    while (left < right && nums[left] == nums[left - 1]) left++;
                    while (left < right && nums[right] == nums[right + 1]) right++;
                }
            }
        }
        return result;
    }

    public static void duplicateZero(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                for (int j = arr.length - 1; j > i; j--) {
                    arr[j] = arr[j - 1];
                }
                i++;
            }
        }
    }

    public static int containsMostWater(int[] arr) {
        int left = 0, right = arr.length - 1;
        int best = 0;
        while (left < right) {
            int area = (Math.min(arr[left], arr[right])) * (right - left);
            best = Math.max(area, best);
            if (left < right) {
                left++;
            } else {
                right--;
            }
        }
        return best;
    }

    public static int trappingRain(int[] arr) {
//        int[] trappingRain = {0,1,0,2,1,0,1,3,2,1,2,1};
        int left = 0, right = arr.length - 1;

        int leftMax = 0, rightMax = 0;
        int result = 0;
        while (left < right) {
            if (leftMax <= rightMax) {
                leftMax = Math.max(left, arr[left]);
                result += leftMax - arr[left];
                left++;
            } else {
                rightMax = Math.max(rightMax, arr[right]);
                result += rightMax - arr[right];
                right--;
            }

        }
        return result;
    }

    public static void sortColors(int[] arr) {


        int left = 0, k = 0;
        int right = arr.length - 1;
        while (k <= right) {
            if (arr[k] == 0) {
                int temp = arr[left];
                arr[left] = arr[k];
                arr[k] = temp;
                left++;
                k++;
            } else if (arr[k] == 2) {
                int temp = arr[k];
                arr[k] = arr[right];
                arr[right] = temp;
                right--;
            } else {
                k++;
            }
        }
    }

    public static int removeDuplicate(int[] arr) {
        int k = 2;
        for (int i = k; i < arr.length; i++) {
            if (arr[i] != arr[k - 2]) {
                arr[k] = arr[i];
                k++;
            }
        }
        return k;
    }

    public static double maxSubArrayAvg(int[] arr, int k) {
        double maxAvg = Double.NEGATIVE_INFINITY;
        for (int i = 0; i < arr.length - k; i++) {
            int sum = 0;
            for (int j = i; j < i + k; j++) {
                sum += arr[j];
            }
            double avg = (double) sum / k;
            maxAvg = Math.max(maxAvg, avg);

        }
        return maxAvg;
    }

    public static double maxSubArrayAvgOpt(int[] arr, int k) {
        int currentSum = 0;
        for (int i = 0; i < k; i++) {
            currentSum += arr[i];
        }
        int maxSum = currentSum;
        for (int i = k; i < arr.length; i++) {
            currentSum = currentSum - arr[i - k] + arr[i];
            maxSum = Math.max(currentSum, maxSum);
        }
        return (double) maxSum / k;
    }

    public static int longestSubString(String string) {
        Set set = new HashSet();
        int left=0,maxLength=0;
        for(int right=0;right<string.length();right++){
            while(set.contains(string.charAt(right))){
                set.remove(string.charAt(left));
                left++;

            }
            set.add(string.charAt(right));
            maxLength = Math.max(maxLength,right-left+1);
        }
        return maxLength;

    }
}

