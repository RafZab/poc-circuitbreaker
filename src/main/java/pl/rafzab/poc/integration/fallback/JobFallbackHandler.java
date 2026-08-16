package pl.rafzab.poc.integration.fallback;

import lombok.RequiredArgsConstructor;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHandler;
import org.springframework.stereotype.Component;
import pl.rafzab.poc.integration.Payload;
import pl.rafzab.poc.integration.service.JobService1;

@Component
@RequiredArgsConstructor
public class JobFallbackHandler implements MessageHandler {

    private final JobService1 jobService1;

    @Override
    public void handleMessage(Message<?> message) {
        Payload messagePayload = (Payload) message.getPayload();
        jobService1.callWithoutError(messagePayload);
    }
}
