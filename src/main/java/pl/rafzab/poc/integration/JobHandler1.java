package pl.rafzab.poc.integration;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.extern.slf4j.Slf4j;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.MessageHandler;
import org.springframework.messaging.MessagingException;
import org.springframework.stereotype.Service;
import pl.rafzab.poc.integration.service.JobService1;

@Slf4j
@Service
public class JobHandler1 implements MessageHandler {

    private final MessageChannel jobFallbackQueue;
    private final JobService1 jobService1;

    public JobHandler1(MessageChannel jobFallbackQueue, JobService1 jobService1) {
        this.jobFallbackQueue = jobFallbackQueue;
        this.jobService1 = jobService1;
    }

    @Override
    @CircuitBreaker(name = "jobHandler1", fallbackMethod = "fallback")
    public void handleMessage(Message<?> message) throws MessagingException {
        Payload messagePayload = (Payload) message.getPayload();
        jobService1.call(messagePayload);
    }


    public void fallback(Message<?> message, Throwable t) {
        log.info("FALLBACK triggered: {}", t.getMessage());
        jobFallbackQueue.send(message);
    }

}
