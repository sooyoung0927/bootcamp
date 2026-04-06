package com.wanted.interceptor;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    // index.html이 아닌 main.html을 첫 화면으로 놓기 위함
    @GetMapping(value={"/","/main"})
    public String mainPage(){
        return "main";
    }

}
