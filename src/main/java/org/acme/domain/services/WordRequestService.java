package org.acme.domain.services;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.acme.infraestructure.messaging.producers.WordProducer;

@ApplicationScoped
public class WordRequestService {

    @Inject
    WordProducer producer;

    public void execute(String word) {
        producer.sendWord(word);
    }
}
