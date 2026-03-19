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

/**
 * REST resource for managing currencies.
 * Provides CRUD operations.
 */
@Path("/currencies")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CurrencyResource {


    /**
     * Returns all currencies.
     *
     * @return list of currencies
     */
    @GET
    public List<Currency> getAll() {
        return InMemoryStorage.getCurrencies();
    }

    /**
     * Returns a currency by its ID.
     *
     * @param id currency ID
     * @return 200 with currency or 404 if not found
     */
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

    /**
     * Creates a new currency.
     *
     * @param currency currency data
     * @param uriInfo  URI context for building resource location
     * @return 201 Created with Location header,
     *         or 409 if currency code already exists
     */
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


    /**
     * Updates an existing currency.
     *
     * @param id currency ID
     * @param currency updated currency data
     * @return 200 OK with updated currency,
     *         404 if not found,
     *         or 409 if code conflicts with another currency
     */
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

    /**
     * Deletes a currency by ID.
     *
     * @param id currency ID
     * @return 204 No Content if deleted,
     *         or 404 if not found
     */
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