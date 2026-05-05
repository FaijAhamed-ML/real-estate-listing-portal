package org.uberapp.slitprojectspring.dto;

public record InquireRequest(

        Long userId ,
        String propertyId ,
        String  description ,
        String name ,
        String contactNumber,
        Long ownerId) {
}
