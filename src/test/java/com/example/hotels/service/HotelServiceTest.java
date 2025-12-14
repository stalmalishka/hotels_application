package com.example.hotels.service;

import com.example.hotels.dto.request.HotelCreateRequestDto;
import com.example.hotels.dto.response.HotelFullResponseDto;
import com.example.hotels.dto.response.HotelShortResponseDto;
import com.example.hotels.entity.Amenity;
import com.example.hotels.entity.Hotel;
import com.example.hotels.exception.notFound.HotelNotFoundException;
import com.example.hotels.mapper.HotelMapper;
import com.example.hotels.repository.AmenityRepository;
import com.example.hotels.repository.HotelRepository;
import com.example.hotels.service.impl.HotelServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.any;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class HotelServiceTest {

    @Mock
    private HotelRepository hotelRepository;

    @Mock
    private AmenityRepository amenityRepository;

    @Mock
    private HotelMapper hotelMapper;

    @InjectMocks
    private HotelServiceImpl hotelService;

    @Test
    void getHotelsShortInfo_shouldReturnListOfShortDtos() {
        Hotel hotel1 = new Hotel();
        Hotel hotel2 = new Hotel();

        when(hotelRepository.findAll()).thenReturn(List.of(hotel1, hotel2));
        when(hotelMapper.toHotelShortResponseDto(any()))
                .thenReturn(new HotelShortResponseDto());

        List<HotelShortResponseDto> result = hotelService.getHotelsShortInfo();

        assertEquals(2, result.size());
        verify(hotelRepository).findAll();
    }

    @Test
    void getHotelFullInfoById_shouldReturnHotel_whenExists() {
        Hotel hotel = new Hotel();
        HotelFullResponseDto dto = new HotelFullResponseDto();

        when(hotelRepository.findById("1")).thenReturn(Optional.of(hotel));
        when(hotelMapper.toDto(hotel)).thenReturn(dto);

        HotelFullResponseDto result = hotelService.getHotelFullInfoById("1");

        assertNotNull(result);
        verify(hotelRepository).findById("1");
    }

    @Test
    void getHotelFullInfoById_shouldThrowException_whenNotFound() {
        when(hotelRepository.findById("404")).thenReturn(Optional.empty());

        assertThrows(
                HotelNotFoundException.class,
                () -> hotelService.getHotelFullInfoById("404")
        );
    }

    @Test
    void createHotel_shouldSaveAndReturnShortDto() {
        HotelCreateRequestDto requestDto = new HotelCreateRequestDto();
        Hotel hotel = new Hotel();
        HotelShortResponseDto responseDto = new HotelShortResponseDto();

        when(hotelMapper.toEntity(requestDto)).thenReturn(hotel);
        when(hotelRepository.save(hotel)).thenReturn(hotel);
        when(hotelMapper.toHotelShortResponseDto(hotel)).thenReturn(responseDto);

        HotelShortResponseDto result = hotelService.createHotel(requestDto);

        assertNotNull(result);
        verify(hotelRepository).save(hotel);
    }

    @Test
    void addAmenities_shouldAddNewAndExistingAmenities() {
        Hotel hotel = new Hotel();
        hotel.setAmenities(new ArrayList<>());

        Amenity existingAmenity = new Amenity();
        existingAmenity.setName("Free WiFi");

        when(hotelRepository.findById("1")).thenReturn(Optional.of(hotel));
        when(amenityRepository.findByName("Free WiFi"))
                .thenReturn(Optional.of(existingAmenity));

        when(amenityRepository.findByName("Parking"))
                .thenReturn(Optional.empty());

        when(amenityRepository.save(any(Amenity.class)))
                .thenAnswer(inv -> inv.getArgument(0));

        hotelService.addAmenities("1", List.of("Free WiFi", "Parking"));

        assertEquals(2, hotel.getAmenities().size());
        verify(hotelRepository).save(hotel);
    }
}
