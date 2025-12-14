package com.example.hotels.service.impl;

import com.example.hotels.dto.request.HotelCreateRequestDto;
import com.example.hotels.dto.request.HotelSearchRequestDto;
import com.example.hotels.dto.response.HotelFullResponseDto;
import com.example.hotels.dto.response.HotelShortResponseDto;
import com.example.hotels.entity.Amenity;
import com.example.hotels.entity.Hotel;
import com.example.hotels.exception.ErrorMessages;
import com.example.hotels.exception.notFound.HotelNotFoundException;
import com.example.hotels.mapper.HotelMapper;
import com.example.hotels.repository.AmenityRepository;
import com.example.hotels.repository.HotelRepository;
import com.example.hotels.repository.specification.HotelSpecification;
import com.example.hotels.service.api.HotelService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class HotelServiceImpl implements HotelService {

    private final HotelRepository hotelRepository;
    private final AmenityRepository amenityRepository;
    private final HotelMapper hotelMapper;

    @Override
    public List<HotelShortResponseDto> getHotelsShortInfo() {
        return hotelRepository.findAll()
                .stream()
                .map(hotelMapper::toHotelShortResponseDto)
                .toList();
    }

    @Override
    public HotelFullResponseDto getHotelFullInfoById(String id) {
        return hotelMapper.toDto(
                hotelRepository.findById(id)
                        .orElseThrow(() -> new HotelNotFoundException(ErrorMessages.HOTEL_NOT_FOUND_MSG)));
    }

    @Override
    public List<HotelShortResponseDto> searchHotelsByCriteria(HotelSearchRequestDto hotelSearchRequestDto) {
        return hotelRepository.findAll(HotelSpecification.search(hotelSearchRequestDto))
                .stream()
                .map(hotelMapper::toHotelShortResponseDto)
                .toList();
    }

    @Override
    public HotelShortResponseDto createHotel(HotelCreateRequestDto hotelCreateRequestDto) {

        Hotel hotel = hotelMapper.toEntity(hotelCreateRequestDto);
        Hotel savedHotel = hotelRepository.save(hotel);
        return hotelMapper.toHotelShortResponseDto(savedHotel);
    }

    @Override
    @Transactional
    public void addAmenities(String hotelId, List<String> amenityNames) {

        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new HotelNotFoundException(ErrorMessages.HOTEL_NOT_FOUND_MSG));

        for (String name : amenityNames) {
            Amenity amenity = amenityRepository.findByName(name)
                    .orElseGet(() -> {
                        Amenity a = new Amenity();
                        a.setName(name);
                        return amenityRepository.save(a);
                    });
            if (!hotel.getAmenities().contains(amenity)) {
                hotel.getAmenities().add(amenity);
            }
        }

        hotelRepository.save(hotel);
    }

    @Override
    public Map<String, Long> getHistogram(String param) {
        return switch (param) {
            case "brand" -> histogramByBrand();
            case "city" -> histogramByCity();
            case "country" -> histogramByCountry();
            case "amenities" -> histogramByAmenities();
            default -> throw new IllegalArgumentException("Unsupported histogram param: " + param);
        };
    }

    private Map<String, Long> histogramByBrand() {
        return hotelRepository.findAll().stream()
                .filter(h -> h.getBrand() != null)
                .collect(Collectors.groupingBy(
                        Hotel::getBrand,
                        Collectors.counting()
                ));
    }

    private Map<String, Long> histogramByCity() {
        return hotelRepository.findAll().stream()
                .filter(h -> h.getAddress() != null && h.getAddress().getCity() != null)
                .collect(Collectors.groupingBy(
                        h -> h.getAddress().getCity(),
                        Collectors.counting()
                ));
    }

    private Map<String, Long> histogramByCountry() {
        return hotelRepository.findAll().stream()
                .filter(h -> h.getAddress() != null && h.getAddress().getCountry() != null)
                .collect(Collectors.groupingBy(
                        h -> h.getAddress().getCountry(),
                        Collectors.counting()
                ));
    }

    private Map<String, Long> histogramByAmenities() {
        return hotelRepository.findAll().stream()
                .filter(h -> h.getAmenities() != null)
                .flatMap(h -> h.getAmenities().stream())
                .collect(Collectors.groupingBy(
                        Amenity::getName,
                        Collectors.counting()
                ));
    }



}
