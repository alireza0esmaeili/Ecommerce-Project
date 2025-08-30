package com.zosh.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;

import java.util.List;


@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductCreateRequest {

    private String title;

    private String description;

    private Integer mrpPrice;

    private Integer sellingPrice;

    private String color;

    private List<String> images;

    private String category;

    private String category2;

    private String category3;

    private String sizes;

}
