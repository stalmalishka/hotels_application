package com.example.hotels.mapper;

import com.example.hotels.dto.ContactDto;
import com.example.hotels.dto.response.HotelFullResponseDto;
import com.example.hotels.entity.Contact;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ContactMapper {

    HotelFullResponseDto.ContactDto toDto(Contact contact);

    @Mapping(target = "id", ignore = true)
    Contact toEntity(ContactDto dto);
}
