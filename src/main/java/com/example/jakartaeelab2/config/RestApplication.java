package com.example.jakartaeelab2.config;

import com.example.jakartaeelab2.rest.CurrencyResource;
import com.example.jakartaeelab2.rest.RateResource;
import com.example.jakartaeelab2.rest.ValidationExceptionMapper;
import org.glassfish.jersey.server.ResourceConfig;
import jakarta.ws.rs.ApplicationPath;

/**
 * REST application configuration.
 * Registers resources and sets base API path.
 */
@ApplicationPath("/api")
public class RestApplication extends ResourceConfig {
    public RestApplication() {
        register(CurrencyResource.class);
        register(RateResource.class);
        register(ValidationExceptionMapper.class);
        packages("com.example.jakartaeelab2");
    }
}