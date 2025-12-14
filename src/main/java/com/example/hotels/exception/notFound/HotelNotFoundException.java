package com.example.hotels.exception.notFound;

import com.example.hotels.enums.ErrorType;
import com.example.hotels.exception.AbstractServiceException;

public class HotelNotFoundException extends AbstractServiceException {
    public HotelNotFoundException(String message) {
        super(message, ErrorType.HOTEL_NOT_FOUND);
    }
}
