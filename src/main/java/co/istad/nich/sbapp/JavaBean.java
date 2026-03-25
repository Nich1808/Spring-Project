package co.istad.nich.sbapp;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class JavaBean {

    @Bean
    @Primary
    public Student studentBean1(){
        //todo
        String id="ISTAD-001";
        String name="Mss. Sam Sreynich";
        return new Student(id, name);
    }

    @Bean
    public Student studentBean2(){
        //todo
        String id="ISTAD-001";
        String name="Mss. Sam Pathaya";
        return new Student(id, name);
    }
}
