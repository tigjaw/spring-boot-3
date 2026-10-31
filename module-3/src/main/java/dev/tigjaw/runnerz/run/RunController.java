package dev.tigjaw.runnerz.run;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RunController {

    private final RunRepo runRepo;

    public RunController(RunRepo runRepo) {
        this.runRepo = runRepo;
    }

    @RequestMapping("/hello")
    public String home() {
        return "Hello, Runnerz!";
    }

    List<Run> findAll() {
        return null;
    }

}