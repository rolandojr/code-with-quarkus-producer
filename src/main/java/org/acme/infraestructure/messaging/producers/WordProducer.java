package org.acme.infraestructure.messaging.producers;

import io.smallrye.reactive.messaging.kafka.api.OutgoingKafkaRecordMetadata;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.acme.domain.models.avro.WordRecord;
import org.apache.kafka.common.header.internals.RecordHeaders;
import org.eclipse.microprofile.reactive.messaging.Channel;
import org.eclipse.microprofile.reactive.messaging.Emitter;
import org.eclipse.microprofile.reactive.messaging.Message;

import java.util.UUID;

@ApplicationScoped
public class WordProducer {

    @Inject
    @Channel("words-out") // Coincide con el nombre en application.yaml
    Emitter<WordRecord> emitter;

    public void sendWord(String word) {
        WordRecord record = WordRecord.newBuilder()
                .setWord(word)
                .build();

        // build headers
        RecordHeaders headers = new RecordHeaders();
        headers.add("traceId", "trace-id".getBytes());
        headers.add("source", "word-service".getBytes());

        OutgoingKafkaRecordMetadata<String> metadata = OutgoingKafkaRecordMetadata.<String>builder()
                .withHeaders(headers)
                .withKey(UUID.randomUUID().toString())
                .build();

        Message<WordRecord> message = Message.of(record)
                .addMetadata(metadata);

        emitter.send(message);
    }
}
