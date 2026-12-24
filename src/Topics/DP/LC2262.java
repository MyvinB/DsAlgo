package Topics.DP;

import java.util.Arrays;

public class LC2262 {

    public static void main(String[] args) {
      String  s = "abbca";
      System.out.println(appealSumOpti(s));
    }

    public static long appealSum(String s) {
        long sum = 0;
        int[] mem = new int[26];
        for(int j=0;j<s.length();j++){
            sum+=recur(s,j,mem,0);
        }
        return sum;
    }

    public static long recur(String s, int j,int[] mem, int count){
        //Base case
        if(j==s.length()) return 0;
        long sum = 0;
        mem[s.charAt(j)-'a']++;
        if(mem[s.charAt(j)-'a']==1){
            count++;
        }
        sum = count+recur(s,j+1,mem,count);
        mem[s.charAt(j)-'a']--;
        return sum;
    }

    public static long appealSumOpti(String s){
        int[] lastIndex = new int[26];
        Arrays.fill(lastIndex,-1);
        long sum = 0;
        int n = s.length();
        for(int i=0;i<s.length();i++){
            sum+=(long)(i-lastIndex[s.charAt(i)-'a'])*(n-i);
            lastIndex[s.charAt(i)-'a'] = i;
        }
        return sum;
    }

    public static long appealSumDp(String s){
        long dp = 0, total =0;
        int[] lastIndex = new int[26];
        Arrays.fill(lastIndex,-1);
        for(int i=0;i<s.length();i++){
            dp+=i-lastIndex[s.charAt(i)-'a'];
            total +=dp;
            lastIndex[s.charAt(i)-'a']=i;
        }
        return total;
    }



}
