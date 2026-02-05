package com.example.studentFormApi;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/fanboy")
public class FanBoyController {

    private List<FanBoyModel> FanBoys = new ArrayList<>();


    @PostMapping
    public FanBoyModel add(@RequestParam String name, @RequestParam String email , @RequestParam String phno){
        FanBoyModel Fanboy = new FanBoyModel(name,email,phno);
        FanBoys.add(Fanboy);
        return Fanboy;
    }

    @GetMapping
    public List<FanBoyModel> getDetails(){
        return FanBoys;
    }

}
