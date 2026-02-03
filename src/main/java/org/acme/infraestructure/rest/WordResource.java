package org.acme.infraestructure.rest;

import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.acme.infraestructure.messaging.producers.WordProducer;

import java.util.Map;

@Path("/words")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class WordResource {

    @Inject
    WordProducer producer;

    @POST
    public Response send(String word) {
        if (word == null || word.isBlank()) {
            return Response.status(Response.Status.BAD_REQUEST).entity("El campo 'word' es obligatorio").build();
        }

        // Enviamos al producer (que internamente construye el Avro y lo manda a Kafka)
        producer.sendWord(word);

        return Response.accepted(Map.of("status", "Mensaje enviado a Kafka", "original", word)).build();
    }
}