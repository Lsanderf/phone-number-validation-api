package com.java10x.phopnenumbervalidation.dto;

import com.google.gson.annotations.SerializedName;

public record PhoneNumberDTO(Boolean valid, String number,
                             @SerializedName("country_name")
                             String country,
                             String country_prefix,
                             String location,
                             String line_type,
                             @SerializedName("carrier")
                String operadora) {
}
