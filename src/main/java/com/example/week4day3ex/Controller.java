package com.example.week4day3ex;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    @GetMapping("/index")
    public String index(){
        return "1/SpringBoot 2/maven 3/popular 4/inlj 5/tuwaiq 6/classRoom";
    }

    @GetMapping("/SpringBoot")
    public String SpringBoot(){
        return "Spring Boot is an open-source, Java-based framework that simplifies the creation of standalone, production-ready Spring applications by providing auto-configuration and sensible defaults";
    }

    @GetMapping("/maven")
    public String maven(){
        return "Maven is a build automation tool developed using the Java programming language. It is primarily used for Java-based projects to manage the build process, including source code compilation, testing, packaging, and more. Maven utilizes the Project Object Model (POM), where the pom.xml file describes the project’s configuration and dependency management.";
    }
    @GetMapping("/popular")
    public String[] depend(){
        String[] deps = {"most popular maven dependency: ","1. Jackson Databind ","2.JUnit ","3.Mockito Core"};
        return deps;
    }

    @GetMapping("/inlj")
    public String inelj(){
        return "IntelliJ IDEA and Eclipse are both prominent Integrated Development Environments (IDEs) for Java development, each with distinct strengths and weaknesses. The choice between them often depends on individual preferences and project requirements.";
    }

    @GetMapping("/tuwaiq")
    public String tuwaiq(){
        return "Tuwaiq Java Boot camp is 300 hours";
    }
    @GetMapping("/classRoom")
    public String classRoom(){
        return "the class room is 2-2";
    }
}
