package co.istad.nich.sbapp;


import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class AnnoationBeen {
    private String name;
    public String getName(){
        return name;
    }
    public void setName(String name){
        this.name= name;
    }
}
