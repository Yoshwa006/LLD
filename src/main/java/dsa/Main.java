package dsa;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int[] arr = new int[]{1,-2,3,-4, 4, 5, 6};
        rotateByK(arr, 9);
        for(int x : arr){
            System.out.println(x);
        }
    }

    public static  int[] replace(int[] arr) {
        int f = arr[0];
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            arr[i] = arr[i + 1];
        }
        arr[n - 1] = f;
        return arr;
    }

    public static int[] rotateByK(int[] arr, int k) {
        int n = arr.length;
        int even = 0;
        ArrayList<Integer> array = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (arr[i] > 0) {
                even++;
                array.add(arr[i]);
            }
        }
        int[] a = new int[array.size()];
        for (int i = 0; i < array.size(); i++) {
            a[i] = array.get(i);
        }
        int times = k % even;
        for (int i = 0; i < times; i++) {
            replace(a);
        }
        int pos = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] > 0) {
                arr[i] = a[pos];
                pos++;
            }
        }
        return arr;
    }


    public static List<List<Integer>> getDiff(int[] arr){
        Arrays.sort(arr);

        List<List<Integer>> ans = new ArrayList<>();

        int m = Integer.MAX_VALUE;

        for(int i=1; i<arr.length; i++){
            m = Math.min(m, arr[i+1] - arr[i]);
        }

        for(int i=1; i<arr.length; i++){
            if(arr[i+1] - arr[i] == m){
                List<Integer> a = new ArrayList<>();
                a.add(arr[i]);
                a.add(arr[i+1]);
                ans.add(a);
            }
        }
        return ans;
    }
}
