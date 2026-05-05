package org.uberapp.slitprojectspring.dto;

public record PropertyResponceDto(



        Long  userId ,
        String description ,
        Long propertyId ,

        String details  ,

        String  location ,

        String contactNumber  ,


        double value ,

        String imagePath

) {
}
