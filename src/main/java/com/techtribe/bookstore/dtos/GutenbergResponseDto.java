package com.techtribe.bookstore.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
public class GutenbergResponseDto {
    private int count;
    private String next;
    private String previous;
    private List<GutenbergBookDto> results;
}