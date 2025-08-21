package rabbitMQ.rabbit_MQ.consumer;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;
import rabbitMQ.rabbit_MQ.config.RabbitMQConfig;
import rabbitMQ.rabbit_MQ.service.SseService;

@Service
public class MessageConsumer {

    private final SseService sseService;

    public MessageConsumer(SseService sseService) {
        this.sseService = sseService;
    }

    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void receiveMessage(String message) {
        System.out.println("Received: " + message);
        sseService.sendMessage(message);
    }
}
