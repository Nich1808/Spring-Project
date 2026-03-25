package co.istad.nich.sbapp;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
public class MyFirstController {

    private final Student student;

    public MyFirstController(Student student){
        this.student= student;
    }

    @GetMapping("/firstApi")
    public Map<String, Object> data() {
        Map<String, Object> data = new HashMap<>();
        data.put("message", "This is my first Spring Boot API");
        data.put("data", student);
        return data;
    }
}





