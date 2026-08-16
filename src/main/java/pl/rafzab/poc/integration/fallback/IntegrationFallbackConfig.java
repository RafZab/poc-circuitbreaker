package pl.rafzab.poc.integration.fallback;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.retry.RetryPolicy;
import org.springframework.integration.channel.QueueChannel;
import org.springframework.integration.dsl.IntegrationFlow;
import org.springframework.integration.dsl.Pollers;
import org.springframework.integration.handler.advice.RequestHandlerRetryAdvice;

import java.time.Duration;


@Configuration
public class IntegrationFallbackConfig {

    private static final Logger log = LoggerFactory.getLogger(IntegrationFallbackConfig.class);

    @Bean
    public QueueChannel jobFallbackQueue() {
        return new QueueChannel(100);
    }

    @Bean
    public RequestHandlerRetryAdvice jobRetryAdvice() {
        RequestHandlerRetryAdvice advice = new RequestHandlerRetryAdvice();

        advice.setRetryPolicy(
                RetryPolicy.builder()
                        .maxRetries(2)
                        .delay(Duration.ofMillis(10_000))
                        .build()
        );

        advice.setRecoveryCallback((context, message) -> {
            log.warn("Job failed after 3 attempts");
            return null;
        });

        return advice;
    }

    @Bean
    public IntegrationFlow jobQueueFlow(JobFallbackHandler jobFallbackHandler, RequestHandlerRetryAdvice jobRetryAdvice) {
        return IntegrationFlow
                .from(jobFallbackQueue())
                .bridge(e -> e.poller(Pollers.fixedDelay(10_000)))
                .enrichHeaders(spec -> spec.header("fallback-queued", true))
                .handle(jobFallbackHandler, e -> e.advice(jobRetryAdvice))
                .get();
    }
}