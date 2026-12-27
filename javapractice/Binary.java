package javapractice;

import java.util.Arrays;

public class Binary {

    public static int BinarySearch(int[] num, int st, int end, int tar) {

        if (num == null || num.length == 0) {
            return -1;
        }
        while (st <= end) {
            int mid = st + (end - st) / 2;
            if (num[mid] > tar) {
                st = mid + 1;
            } else if (num[mid] < tar) {
                end = mid - 1;
            } else {
                return mid;
            }
        }
        return -1;
    }

    public static int recusrsive(int[] num, int st, int end, int tar) {
        if (num == null || num.length == 0) {
            return -1;
        }

        int mid = st + (end - st) / 2;
        if (num[mid] > tar) {
            st = mid + 1;
            recusrsive(num, mid + 1, end, tar);
        } else if (num[mid] < tar) {
            end = mid - 1;
            recusrsive(num, st, mid - 1, tar);
        } else {
            return mid;
        }

        return -1;
    }

    public static void main() {
        int[] numbers = { 10, 60, 50, 45, 35, 95 };
        Arrays.sort(numbers);

        int start = 0;
        int end = numbers.length - 1;
        int target = 45;

        System.out.println(BinarySearch(numbers, start, end, target));
        System.out.println(recusrsive(numbers, start, end, target));
        System.out.print(Arrays.toString(numbers));
    }
}
