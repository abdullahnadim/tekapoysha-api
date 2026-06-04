package com.tekapoysha.api.controller;

import com.tekapoysha.api.service.UniversalModuleService;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/modules")
@CrossOrigin(origins = "http://localhost:3000")
public class UniversalModuleController {

    private final UniversalModuleService universalService;

    public UniversalModuleController(UniversalModuleService universalService) {
        this.universalService = universalService;
    }

    // Endpoint to GET data: /api/modules/{collectionName}/user/{userId}
    @GetMapping("/{collectionName}/user/{userId}")
    public List<Map<String, Object>> getRecords(@PathVariable String collectionName, @PathVariable String userId) {
        try {
            return universalService.getRecords(collectionName, userId);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    // Endpoint to ADD data: /api/modules/{collectionName}/add
    @PostMapping("/{collectionName}/add")
    public Map<String, String> addRecord(@PathVariable String collectionName, @RequestBody Map<String, Object> data) {
        Map<String, String> response = new HashMap<>();
        try {
            String newId = universalService.addRecord(collectionName, data);
            response.put("status", "success");
            response.put("id", newId);
            return response;
        } catch (Exception e) {
            response.put("status", "error");
            response.put("message", e.getMessage());
            return response;
        }
    }

    // Endpoint to UPDATE data: /api/modules/{collectionName}/update/{id}
    @PutMapping("/{collectionName}/update/{id}")
    public Map<String, String> updateRecord(@PathVariable String collectionName, @PathVariable String id, @RequestBody Map<String, Object> data) {
        Map<String, String> response = new HashMap<>();
        try {
            universalService.updateRecord(collectionName, id, data);
            response.put("status", "success");
            return response;
        } catch (Exception e) {
            response.put("status", "error");
            return response;
        }
    }

    // Endpoint to DELETE data: /api/modules/{collectionName}/delete/{id}
    @DeleteMapping("/{collectionName}/delete/{id}")
    public Map<String, String> deleteRecord(@PathVariable String collectionName, @PathVariable String id) {
        Map<String, String> response = new HashMap<>();
        try {
            universalService.deleteRecord(collectionName, id);
            response.put("status", "success");
            return response;
        } catch (Exception e) {
            response.put("status", "error");
            return response;
        }
    }
}