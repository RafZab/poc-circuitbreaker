package pl.rafzab.poc.integration.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pl.rafzab.poc.integration.Payload;

@Slf4j
@Service
public class JobService1 {

    public void call(Payload payload){
        log.info("Make job {}", payload);
        throw new RuntimeException("hihi");
    }

    public void callWithoutError(Payload payload){
        log.info("Make callWithoutError job {}", payload);
    }
}
