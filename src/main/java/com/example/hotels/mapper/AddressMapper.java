package com.example.hotels.mapper;

import com.example.hotels.dto.AddressDto;
import com.example.hotels.dto.response.HotelFullResponseDto;
import com.example.hotels.entity.Address;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AddressMapper {

    HotelFullResponseDto.AddressDto toDto(Address address);

    @Mapping(target = "id", ignore = true)
    Address toEntity(AddressDto dto);
}
