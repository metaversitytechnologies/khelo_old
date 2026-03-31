package com.exchange.requestmodel;

import lombok.Data;

import javax.validation.constraints.Min;

@Data
public class UpdateModifier {
    private  String id ;
    private String subAdminId;;
    @Min(value = 1, message = "aura must be at least 1")
    private int aura ;
}