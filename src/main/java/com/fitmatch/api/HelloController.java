package com.fitmatch.api;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class HelloController {
    @GetMapping({"/","/api/health"})
    public Map<String,Object> health(){
        return Map.of("ok", true, "app", "fitmatch");
    }
}
