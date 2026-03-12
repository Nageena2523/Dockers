package com.springboot.docker;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("docker")
public class DockerTestController {
@GetMapping("getName")
    public String GetName(){

    return "nageena";
    }
    @GetMapping("Hi")
    public String Hi(){

    return "your java stop";
    }
    @GetMapping("hello")
    public String hello(){
    return "Hi Nageena";
    }
    @GetMapping("bye")
    public String bye(){
    return "Bye";
    }
}
