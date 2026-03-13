package org.example.ss12.dto.request;

import lombok.Data;

@Data
public class SupplyCreateRequest {
    private String name;
    private String specification;
    private String provider;
}
