package com.bfhl.bfhlapi.controller;

import com.bfhl.bfhlapi.dto.BfhlRequest;
import com.bfhl.bfhlapi.dto.BfhlResponse;
import com.bfhl.bfhlapi.service.BfhlService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bfhl")
@CrossOrigin(origins = "*")
public class BfhlController {

    private final BfhlService bfhlService;

    // Constructor injection (best practice)
    public BfhlController(BfhlService bfhlService) {
        this.bfhlService = bfhlService;
    }
     @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("OK");
    }

    @PostMapping
    public ResponseEntity<BfhlResponse> processData(@RequestBody BfhlRequest request) {
        try {
            // Validate: data field must be present and non-empty
            if (request == null || request.getData() == null || request.getData().isEmpty()) {
                BfhlResponse error = new BfhlResponse();
                error.setSuccess(false);
                return ResponseEntity.badRequest().body(error);
            }

            BfhlResponse response = bfhlService.processData(request);
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            BfhlResponse error = new BfhlResponse();
            error.setSuccess(false);
            return ResponseEntity.internalServerError().body(error);
        }
    }
}
