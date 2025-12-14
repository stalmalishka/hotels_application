package com.example.hotels.service.api;

import com.example.hotels.dto.request.HotelCreateRequestDto;
import com.example.hotels.dto.response.HotelFullResponseDto;
import com.example.hotels.dto.request.HotelSearchRequestDto;
import com.example.hotels.dto.response.HotelShortResponseDto;

import java.util.List;
import java.util.Map;

public interface HotelService {

    List<HotelShortResponseDto> getHotelsShortInfo();

    HotelFullResponseDto getHotelFullInfoById(String id);

    List<HotelShortResponseDto> searchHotelsByCriteria(HotelSearchRequestDto hotelSearchRequestDto);

    HotelShortResponseDto createHotel(HotelCreateRequestDto hotelCreateRequestDto);

    void addAmenities(String hotelId, List<String> amenityNames);

    Map<String, Long> getHistogram(String param);
}
