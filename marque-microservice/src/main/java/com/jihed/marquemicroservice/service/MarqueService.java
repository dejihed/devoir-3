package com.jihed.marquemicroservice.service;

import com.jihed.marquemicroservice.dto.MarqueDto;

public interface MarqueService {
    MarqueDto getMarqueByCode(String code);
}
