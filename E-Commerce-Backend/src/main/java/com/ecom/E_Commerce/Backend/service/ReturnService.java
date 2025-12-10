package com.ecom.E_Commerce.Backend.service;

import com.ecom.E_Commerce.Backend.dto.ReturnRequestDto;
import com.ecom.E_Commerce.Backend.dto.ReturnResponseDto;
import com.ecom.E_Commerce.Backend.entity.ReturnStatus;

import java.util.List;

public interface ReturnService {

    ReturnResponseDto applyReturn(ReturnRequestDto dto);

    ReturnResponseDto updateStatus(Long returnId, ReturnStatus status, String adminNote) throws Exception;

    List<ReturnResponseDto> getReturnsByUser(Long userId);

    List<ReturnResponseDto> getAllReturns();
}
