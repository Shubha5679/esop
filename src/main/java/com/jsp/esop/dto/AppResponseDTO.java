package com.jsp.esop.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AppResponseDTO {

    private String statusCode;
    private  String status;
    private String errorMessage;
    private Object data;

}
