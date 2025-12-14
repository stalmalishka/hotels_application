package com.example.hotels.mapper;

import com.example.hotels.dto.ArrivalTimeDto;
import com.example.hotels.dto.response.HotelFullResponseDto;
import com.example.hotels.entity.ArrivalTime;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ArrivalTimeMapper {

    HotelFullResponseDto.ArrivalTimeDto toDto(ArrivalTime arrivalTime);

    @Mapping(target = "id", ignore = true)
    ArrivalTime toEntity(ArrivalTimeDto dto);
}
