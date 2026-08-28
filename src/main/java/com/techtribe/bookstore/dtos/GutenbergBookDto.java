package com.techtribe.bookstore.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
@Getter
@Setter
public class GutenbergBookDto {
    private Long id;
    private String title;
    private List<GutenbergAuthorDto> authors;
    private List<String> subjects;

    @JsonProperty("download_count")
    private Long downloadCount;

    @JsonProperty("cover_image")
    private String coverImage;
}