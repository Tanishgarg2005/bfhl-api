package com.example.bfhl_api.util;

import java.util.*;

public class MathUtil {

    public static List<Integer> fibonacci(int n) {
        List<Integer> res = new ArrayList<>();
        int a = 0, b = 1;
        for (int i = 0; i < n; i++) {
            res.add(a);
            int c = a + b;
            a = b;
            b = c;
        }
        return res;
    }

    public static List<Integer> primes(List<Integer> nums) {
        List<Integer> res = new ArrayList<>();
        for (int n : nums) if (isPrime(n)) res.add(n);
        return res;
    }

    private static boolean isPrime(int n) {
        if (n <= 1) return false;
        for (int i = 2; i * i <= n; i++)
            if (n % i == 0) return false;
        return true;
    }

    public static int lcm(List<Integer> nums) {
        int res = nums.get(0);
        for (int i = 1; i < nums.size(); i++)
            res = res * nums.get(i) / gcd(res, nums.get(i));
        return res;
    }

    public static int hcf(List<Integer> nums) {
        int res = nums.get(0);
        for (int i = 1; i < nums.size(); i++)
            res = gcd(res, nums.get(i));
        return res;
    }

    private static int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
