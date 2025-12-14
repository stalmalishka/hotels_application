package com.example.hotels.swagger;

import com.example.hotels.dto.request.HotelCreateRequestDto;
import com.example.hotels.dto.response.HotelFullResponseDto;
import com.example.hotels.dto.response.HotelShortResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Map;

@Tag(name = "Hotels")
public interface HotelControllerSwaggerDescriptor {

    @Operation(
            summary = "Get list of all hotels (short info)",
            description = "Returns a list of hotels with short information"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Hotels retrieved successfully",
            content = @Content(schema = @Schema(implementation = HotelShortResponseDto.class))
    )
    List<HotelShortResponseDto> getHotels();

    @Operation(
            summary = "Get hotel by id",
            description = "Returns full information about a hotel by its id"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Hotel found",
            content = @Content(schema = @Schema(implementation = HotelFullResponseDto.class))
    )
    @ApiResponse(responseCode = "500", description = "Hotel not found")
    HotelFullResponseDto getHotelById(
            @Parameter(description = "Hotel ID", required = true)
            @PathVariable String id
    );

    @Operation(
            summary = "Search hotels",
            description = """
                    Search hotels by optional parameters:
                    name, brand, city, country, amenities.
                    All parameters are optional.
                    """
    )
    @ApiResponse(
            responseCode = "200",
            description = "Hotels retrieved successfully",
            content = @Content(schema = @Schema(implementation = HotelShortResponseDto.class))
    )
    List<HotelShortResponseDto> searchHotels(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String brand,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String country,
            @RequestParam(required = false)
            @Parameter(description = "List of amenities (multiple values allowed)")
            List<String> amenities
    );

    @Operation(
            summary = "Create new hotel",
            description = "Creates a new hotel and returns its short information"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Hotel created successfully",
            content = @Content(schema = @Schema(implementation = HotelShortResponseDto.class))
    )
    HotelShortResponseDto createHotel(
            @RequestBody HotelCreateRequestDto hotelCreateRequestDto
    );

    @Operation(
            summary = "Add amenities to hotel",
            description = "Adds a list of amenities to the specified hotel"
    )
    @ApiResponse(responseCode = "200", description = "Amenities added successfully")
    ResponseEntity<Void> addAmenities(
            @PathVariable String id,
            @RequestBody List<String> amenities
    );

    @Operation(
            summary = "Get hotels histogram",
            description = """
                    Returns a histogram of hotels grouped by:
                    brand, city, country or amenities
                    """
    )
    @ApiResponse(
            responseCode = "200",
            description = "Histogram retrieved successfully",
            content = @Content(schema = @Schema(implementation = Map.class))
    )
    Map<String, Long> getHistogram(
            @Parameter(description = "Histogram parameter: brand | city | country | amenities")
            @PathVariable String param
    );
}
