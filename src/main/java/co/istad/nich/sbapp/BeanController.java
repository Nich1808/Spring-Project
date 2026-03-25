package co.istad.nich.sbapp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class BeanController {

    //Declare dependency(optional)
    private final AnnoationBeen bean1;
    private AnnoationBeen bean2;

    //Inject dependency(constructor-based)
    public BeanController(AnnoationBeen bean1){
        this.bean1=bean1;
    }

    //Inject dependency(setter-based)
    @Autowired
    public void setBeen2(AnnoationBeen bean2){
        this.bean2=bean2;
    }

    @GetMapping("/bean")
    public List<AnnoationBeen> getBeans(){
       this.bean1.setName("Nich");
       this.bean2.setName("Panha");
        return List.of(bean1, bean2);
    };
    }
