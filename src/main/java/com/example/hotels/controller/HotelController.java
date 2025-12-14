package com.example.hotels.controller;

import com.example.hotels.dto.request.HotelCreateRequestDto;
import com.example.hotels.dto.request.HotelSearchRequestDto;
import com.example.hotels.dto.response.HotelFullResponseDto;
import com.example.hotels.dto.response.HotelShortResponseDto;
import com.example.hotels.service.api.HotelService;
import com.example.hotels.swagger.HotelControllerSwaggerDescriptor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/property-view")
@RequiredArgsConstructor
public class HotelController implements HotelControllerSwaggerDescriptor {

    private final HotelService hotelService;

    @Override
    @GetMapping("/hotels")
    public List<HotelShortResponseDto> getHotels() {
        return hotelService.getHotelsShortInfo();
    }

    @Override
    @GetMapping("/hotels/{id}")
    public HotelFullResponseDto getHotelById(@PathVariable String id) {
        return hotelService.getHotelFullInfoById(id);
    }

    @Override
    @GetMapping("/search")
    public List<HotelShortResponseDto> searchHotels(@RequestParam(required = false) String name,
                                                    @RequestParam(required = false) String brand,
                                                    @RequestParam(required = false) String city,
                                                    @RequestParam(required = false) String country,
                                                    @RequestParam(required = false) List<String> amenities) {

        HotelSearchRequestDto hotelSearchRequestDto = new HotelSearchRequestDto();
        hotelSearchRequestDto.setName(name);
        hotelSearchRequestDto.setBrand(brand);
        hotelSearchRequestDto.setCity(city);
        hotelSearchRequestDto.setCountry(country);
        hotelSearchRequestDto.setAmenities(amenities);

        return hotelService.searchHotelsByCriteria(hotelSearchRequestDto);
    }

    @Override
    @PostMapping("/hotels")
    @ResponseStatus(HttpStatus.CREATED)
    public HotelShortResponseDto createHotel(@RequestBody HotelCreateRequestDto hotelCreateRequestDto) {

        return hotelService.createHotel(hotelCreateRequestDto);
    }

    @Override
    @PostMapping("/hotels/{id}/amenities")
    public ResponseEntity<Void> addAmenities(@PathVariable String id,
                                             @RequestBody List<String> amenities){
        hotelService.addAmenities(id, amenities);
        return ResponseEntity.ok().build();
    }

    @Override
    @GetMapping("/histogram/{param}")
    public Map<String, Long> getHistogram(@PathVariable String param){
        return hotelService.getHistogram(param);
    }

}
