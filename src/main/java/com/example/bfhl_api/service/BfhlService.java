package com.example.bfhl_api.service;

import com.example.bfhl_api.util.MathUtil;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class BfhlService {

    public Object process(String key, Object value) {

        try {
            switch (key.toLowerCase()) {

                case "fibonacci": {
                    int n = ((Number) value).intValue();
                    return MathUtil.fibonacci(n);
                }

                case "prime": {
                    List<Integer> nums = toIntList(value);
                    return MathUtil.primes(nums);
                }

                case "lcm": {
                    List<Integer> nums = toIntList(value);
                    return MathUtil.lcm(nums);
                }

                case "hcf": {
                    List<Integer> nums = toIntList(value);
                    return MathUtil.hcf(nums);
                }

                case "ai": {
                   
                    String text = value.toString().trim();
                    return text.split("\\s+")[0];
                }

                default:
                    throw new IllegalArgumentException("Invalid key");

            }
        } catch (Exception e) {
            throw new RuntimeException("Processing error: " + e.getMessage());
        }
    }

    private List<Integer> toIntList(Object value) {
        List<?> raw = (List<?>) value;
        List<Integer> nums = new ArrayList<>();
        for (Object o : raw) {
            nums.add(((Number) o).intValue());
        }
        return nums;
    }
}
