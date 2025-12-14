package com.example.hotels.repository.specification;

import com.example.hotels.dto.request.HotelSearchRequestDto;
import com.example.hotels.entity.Address;
import com.example.hotels.entity.Amenity;
import com.example.hotels.entity.Hotel;
import com.example.hotels.util.constants.SearchConstants;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;

public class HotelSpecification {

    public static Specification<Hotel> search(HotelSearchRequestDto request) {
        return (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            if (request.getName() != null) {
                predicates.add(
                        cb.like(
                                cb.lower(root.get("name")),
                                SearchConstants.WILDCARD + request.getName().toLowerCase() + SearchConstants.WILDCARD
                        )
                );
            }

            if (request.getBrand() != null) {
                predicates.add(
                        cb.equal(root.get("brand"), request.getBrand())
                );
            }

            if (request.getCity() != null) {
                Join<Hotel, Address> address = root.join("address");
                predicates.add(
                        cb.equal(
                                cb.lower(address.get("city")),
                                request.getCity().toLowerCase()
                        )
                );
            }

            if (request.getCountry() != null) {
                Join<Hotel, Address> address = root.join("address");
                predicates.add(
                        cb.equal(
                                cb.lower(address.get("country")),
                                request.getCountry().toLowerCase()
                        )
                );
            }

            if (request.getAmenities() != null && !request.getAmenities().isEmpty()) {
                Join<Hotel, Amenity> amenities = root.join("amenities");
                predicates.add(
                        amenities.get("name").in(request.getAmenities())
                );
                query.distinct(true);
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
