package com.example.bfhl_api.controller;

import com.example.bfhl_api.service.BfhlService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
public class BfhlController {

    private static final String EMAIL = "tanish2382.be23@chitkara.edu.in";
    private final BfhlService service;

    public BfhlController(BfhlService service) {
        this.service = service;
    }

    
    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> res = new HashMap<>();
        res.put("is_success", true);
        res.put("official_email", EMAIL);
        return ResponseEntity.ok(res);
    }

   
    @PostMapping("/bfhl")
    public ResponseEntity<Map<String, Object>> bfhl(
            @RequestBody(required = false) Map<String, Object> body) {

        Map<String, Object> res = new HashMap<>();

        try {
            if (body == null || body.isEmpty()) {
                throw new IllegalArgumentException("Request body is empty");
            }

            if (body.size() != 1) {
                throw new IllegalArgumentException("Exactly one key is required");
            }

            String key = body.keySet().iterator().next();
            Object value = body.get(key);

            Object result = service.process(key, value);

            res.put("is_success", true);
            res.put("official_email", EMAIL);
            res.put("data", result);

            return ResponseEntity.ok(res);

        } catch (IllegalArgumentException e) {
            res.put("is_success", false);
            res.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(res);

        } catch (Exception e) {
            res.put("is_success", false);
            res.put("error", "Internal server error");
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(res);
        }
    }
}
