package com.heritagelense.heritage.dto;

import com.heritagelense.heritage.enums.HeritageCategory;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record HeritageRequest(

        @NotBlank(message = "Title is required")
        @Size(max = 150)
        String title,

        @NotBlank(message = "Description is required")
        String description,

        @NotNull(message = "Category is required")
        HeritageCategory category,

        String region,

        String location,

        String culturalSignificance

) {
}