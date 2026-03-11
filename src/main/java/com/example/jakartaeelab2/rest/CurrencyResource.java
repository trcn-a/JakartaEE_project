package com.example.jakartaeelab2.rest;

import com.example.jakartaeelab2.model.Currency;
import com.example.jakartaeelab2.repository.InMemoryStorage;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.UriInfo;

import java.net.URI;
import java.util.List;

@Path("/currencies")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CurrencyResource {

    @GET
    public List<Currency> getAll() {
        return InMemoryStorage.getCurrencies();
    }

    @GET
    @Path("/{id}")
    public Response getById(@PathParam("id") int id) {
        Currency currency = InMemoryStorage.getCurrencyById(id);

        if (currency == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Валюту не знайдено")
                    .build();
        }

        return Response.ok(currency).build();
    }

    @POST
    public Response create(@Valid Currency currency, @Context UriInfo uriInfo) {
        if (InMemoryStorage.existsCurrencyCode(currency.getCode())) {
            return Response.status(Response.Status.CONFLICT)
                    .entity("Валюта з таким кодом вже існує")
                    .build();
        }

        Currency created = InMemoryStorage.addCurrency(currency.getCode(), currency.getName());

        URI uri = uriInfo.getAbsolutePathBuilder()
                .path(String.valueOf(created.getId()))
                .build();

        return Response.created(uri)
                .entity(created)
                .build();
    }

    @PUT
    @Path("/{id}")
    public Response update(@PathParam("id") int id, @Valid Currency currency) {
        Currency existing = InMemoryStorage.getCurrencyById(id);

        if (existing == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Валюту не знайдено")
                    .build();
        }

        if (InMemoryStorage.existsCurrencyCodeExceptId(currency.getCode(), id)) {
            return Response.status(Response.Status.CONFLICT)
                    .entity("Інша валюта з таким кодом уже існує")
                    .build();
        }

        InMemoryStorage.updateCurrency(id, currency.getCode(), currency.getName());

        Currency updated = InMemoryStorage.getCurrencyById(id);
        return Response.ok(updated).build();
    }

    @DELETE
    @Path("/{id}")
    public Response delete(@PathParam("id") int id) {
        boolean deleted = InMemoryStorage.deleteCurrency(id);

        if (!deleted) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("Валюту не знайдено")
                    .build();
        }

        return Response.noContent().build();
    }
}