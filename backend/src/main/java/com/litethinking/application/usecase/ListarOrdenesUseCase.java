package com.litethinking.application.usecase;

import com.litethinking.application.dto.OrdenResponseDto;
import com.litethinking.application.mapper.OrdenMapper;
import com.litethinking.domain.repository.OrdenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ListarOrdenesUseCase {

    private final OrdenRepository ordenRepository;

    public List<OrdenResponseDto> execute() {
        return ordenRepository.findAll().stream()
                .map(OrdenMapper::toResponseDto)
                .toList();
    }
}
