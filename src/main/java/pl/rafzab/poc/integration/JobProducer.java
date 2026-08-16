package pl.rafzab.poc.integration;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.integration.support.MessageBuilder;
import org.springframework.messaging.MessageChannel;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class JobProducer {

    private final MessageChannel job1;

//    @Scheduled(fixedRate = 1000)
    public void produceJob(){
        var message = MessageBuilder
                .withPayload(new Payload(UUID.randomUUID().toString()))
                .build();


        log.info("Send job message {}", message);
        job1.send(message);
        log.info("End job message {}", message);
    }
}
