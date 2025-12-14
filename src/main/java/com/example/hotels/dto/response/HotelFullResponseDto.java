package com.example.hotels.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class HotelFullResponseDto {

    private String id;
    private String name;
    private String description;
    private String brand;

    private AddressDto address;
    private ContactDto contacts;
    private ArrivalTimeDto arrivalTime;
    private List<String> amenities;

    @Data
    public static class AddressDto {
        private String houseNumber;
        private String street;
        private String city;
        private String country;
        private String postCode;
    }

    @Data
    public static class ContactDto {
        private String phone;
        private String email;
    }

    @Data
    public static class ArrivalTimeDto {
        private String checkIn;
        private String checkOut;
    }
}
