package com.example.hotels.mapper;

import com.example.hotels.dto.request.HotelCreateRequestDto;
import com.example.hotels.dto.response.HotelFullResponseDto;
import com.example.hotels.dto.response.HotelShortResponseDto;
import com.example.hotels.entity.Address;
import com.example.hotels.entity.Hotel;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring",
        uses = {AddressMapper.class, ContactMapper.class, ArrivalTimeMapper.class})
public interface HotelMapper {

    @Mapping(
            target = "address",
            expression = "java(formatAddress(hotel.getAddress()))"
    )
    @Mapping(
            target = "phone",
            expression = "java(hotel.getContact().getPhone())"
    )
    HotelShortResponseDto toHotelShortResponseDto(Hotel hotel);

    default String formatAddress(Address a) {
        if (a == null) return null;

        return a.getHouseNumber() + " " +
                a.getStreet() + ", " +
                a.getCity() + ", " +
                a.getPostCode() + ", " +
                a.getCountry();
    }

    @Mapping(target = "address", source = "address")
    @Mapping(target = "contacts", source = "contact")
    @Mapping(target = "arrivalTime", source = "arrivalTime")
    @Mapping(target = "amenities", expression = "java(hotel.getAmenities().stream().map(a -> a.getName()).toList())")
    HotelFullResponseDto toDto(Hotel hotel);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "amenities", ignore = true)
    @Mapping(target = "contact", source = "contacts")
    Hotel toEntity(HotelCreateRequestDto hotelCreateRequestDto);
}
