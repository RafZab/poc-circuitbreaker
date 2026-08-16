package pl.rafzab.poc.integration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.channel.DirectChannel;
import org.springframework.integration.dsl.IntegrationFlow;
import org.springframework.messaging.MessageChannel;

@Configuration
public class IntegrationConfig {

    @Bean
    public MessageChannel job1() {
        return new DirectChannel();
    }

    @Bean
    public IntegrationFlow job1Flow(JobHandler1 jobService1) {
        return IntegrationFlow
                .from(job1())
                .handle(jobService1)
                .get();
    }
}