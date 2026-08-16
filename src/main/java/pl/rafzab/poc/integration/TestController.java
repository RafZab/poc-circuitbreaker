package pl.rafzab.poc.integration;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class TestController {

    private final JobProducer jobProducer;

    @GetMapping
    private String test(){
        for (int i = 0; i < 1; i++) {
            jobProducer.produceJob();
        }

        return "OK";
    }
}
