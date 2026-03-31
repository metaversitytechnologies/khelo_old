package com.exchange.api.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;

@Data
@Document(value = "t_bet_modifier")
@AllArgsConstructor
@NoArgsConstructor
public class BetModifier {
    @Id
    private String id;
    private int subAdminId;
    @NotNull(message = "aura Not Found")
    @Min(value = 1, message = "aura must be at least 1")
    private int aura ;
    @Min(value = 10000 ,message = "AuraExposure value must be at least 10000")
    @Max(value = 1000000, message = "The maximum value for auraExposure is 1000000.")
    private int auraExposure ;
    private String userId ;
}