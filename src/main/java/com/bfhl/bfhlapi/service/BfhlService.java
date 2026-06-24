package com.bfhl.bfhlapi.service;

import com.bfhl.bfhlapi.dto.BfhlRequest;
import com.bfhl.bfhlapi.dto.BfhlResponse;

public interface BfhlService {
    BfhlResponse processData(BfhlRequest request);
}
