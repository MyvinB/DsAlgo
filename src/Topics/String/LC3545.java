package Topics.String;

import java.util.Arrays;

public class LC3545 {

    public static void main(String[] args) {
        System.out.println(minDeletion("uxyhf",7));
    }

    public static int minDeletion(String s, int k) {
        int[] arr = new int[26];
        for(int i=0;i<s.length();i++){
            arr[s.charAt(i)-'a']++;
        }
        Arrays.sort(arr);
        int sum = 0;
        for (int i = 0; i < 26 - k; i++) {
            sum += arr[i];
        }
        return sum;
    }
}
