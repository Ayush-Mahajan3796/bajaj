package com.example.demo.service;

import com.example.demo.dto.BfhlRequestDto;
import com.example.demo.dto.BfhlResponseDto;

public interface BfhlService {
    BfhlResponseDto processData(BfhlRequestDto request);
}
