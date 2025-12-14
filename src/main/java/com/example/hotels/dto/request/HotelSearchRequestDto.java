package com.example.hotels.dto.request;

import lombok.Data;

import java.util.List;

@Data
public class HotelSearchRequestDto {

    private String name;
    private String brand;
    private String city;
    private String country;
    private List<String> amenities;
}
