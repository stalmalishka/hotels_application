package com.example.hotels.dto.response;

import lombok.Data;

@Data
public class HotelShortResponseDto {
    private String id;
    private String name;
    private String description;
    private String address;
    private String phone;
}
