package com.eauction.RegistrationService.configuration.record;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;


@ConfigurationProperties(prefix = "app")
@Validated
public record DbConfigurationModel(

        @NotBlank
        String masterDbUrl,
        @NotBlank
        String masterDbUser,
        @NotBlank
        String masterDbPassword,
        @NotBlank
        String masterDbDriver,
        @NotNull
        int masterDbMaxConn,
        @NotNull
        int masterDbMinConn



) {
}

