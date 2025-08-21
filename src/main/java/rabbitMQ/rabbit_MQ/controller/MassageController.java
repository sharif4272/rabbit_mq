package rabbitMQ.rabbit_MQ.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;
import rabbitMQ.rabbit_MQ.service.SseService;

@RestController
public class MassageController {

    private final SseService service;

    public MassageController(SseService service) {
        this.service = service;
    }


    @GetMapping("/stream")
    public SseEmitter getMessage(){
        return service.createEmitter();
    }
}
