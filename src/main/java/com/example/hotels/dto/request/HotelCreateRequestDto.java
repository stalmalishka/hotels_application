package com.example.hotels.dto.request;

import com.example.hotels.dto.AddressDto;
import com.example.hotels.dto.ArrivalTimeDto;
import com.example.hotels.dto.ContactDto;
import lombok.Data;

@Data
public class HotelCreateRequestDto {

    private String name;
    private String description;
    private String brand;

    private AddressDto address;
    private ContactDto contacts;
    private ArrivalTimeDto arrivalTime;
}
