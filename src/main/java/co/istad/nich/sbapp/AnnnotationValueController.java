package co.istad.nich.sbapp;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class AnnnotationValueController {

    @Value("${spring.application.name}")
    private String appName;

    @Value("${server.port}")
    private Integer appPort;

    @GetMapping("/data")
    public Map<String, Object> getData(){
        return Map.of(
                "name", appName,
                "port", appPort
        );
    }
}
