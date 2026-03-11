package com.example.jakartaeelab2.rest;

import com.example.jakartaeelab2.model.Currency;
import com.example.jakartaeelab2.model.Rate;
import com.example.jakartaeelab2.repository.InMemoryStorage;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Path("/rates")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RateResource {

    @GET
    public Response getRates(
            @QueryParam("code") String code,
            @QueryParam("from") String from,
            @QueryParam("to") String to,
            @DefaultValue("0") @QueryParam("page") int page,
            @DefaultValue("10") @QueryParam("size") int size
    ) {
        if (page < 0 || size <= 0) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("page має бути >= 0, size має бути > 0")
                    .build();
        }

        LocalDate fromDate = null;
        LocalDate toDate = null;

        try {
            if (from != null && !from.isBlank()) {
                fromDate = LocalDate.parse(from);
            }
            if (to != null && !to.isBlank()) {
                toDate = LocalDate.parse(to);
            }
        } catch (Exception e) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Невірний формат дати. Використовуйте YYYY-MM-DD")
                    .build();
        }

        List<Rate> items = InMemoryStorage.findRates(code, fromDate, toDate, page, size);
        int total = InMemoryStorage.countRates(code, fromDate, toDate);

        Map<String, Object> result = new HashMap<>();
        result.put("page", page);
        result.put("size", size);
        result.put("total", total);
        result.put("items", items);

        return Response.ok(result).build();
    }

    @POST
    public Response create(@Valid Rate rate) {
        if (rate.getCurrency() == null || rate.getCurrency().getCode() == null) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Потрібно передати currency.code")
                    .build();
        }

        Currency currency = InMemoryStorage.getCurrencyByCode(rate.getCurrency().getCode());

        if (currency == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Валюту з таким кодом не знайдено")
                    .build();
        }

        boolean saved = InMemoryStorage.addRate(
                currency.getCode(),
                rate.getDate(),
                rate.getValue()
        );

        if (!saved) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity("Не вдалося зберегти курс")
                    .build();
        }

        Rate created = new Rate(
                currency,
                rate.getDate(),
                rate.getValue(),
                null
        );

        return Response.status(Response.Status.CREATED)
                .entity(created)
                .build();
    }
}