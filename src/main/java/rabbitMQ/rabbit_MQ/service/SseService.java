package rabbitMQ.rabbit_MQ.service;


import org.springframework.stereotype.Component;
import org.springframework.web.servlet.mvc.method.annotation.SseEmitter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Component
public class SseService {

    private final List<SseEmitter> emitters = new ArrayList<>();
    private final List<String> messageHistory = new ArrayList<>();

    public SseEmitter createEmitter() {
        SseEmitter emitter = new SseEmitter(Long.MAX_VALUE);
        synchronized (emitters) {
            emitters.add(emitter);
        }

        // Send existing messages to new emitter
        synchronized (messageHistory) {
            for (String msg : messageHistory) {
                try {
                    emitter.send(msg);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        emitter.onCompletion(() -> removeEmitter(emitter));
        emitter.onTimeout(() -> removeEmitter(emitter));
        return emitter;
    }

    public void sendMessage(String message) {
        synchronized (messageHistory) {
            messageHistory.add(message); // save for new SSE connections
        }

        synchronized (emitters) {
            emitters.forEach(emitter -> {
                try {
                    emitter.send(message);
                } catch (IOException e) {
                    removeEmitter(emitter);
                }
            });
        }
    }

    private void removeEmitter(SseEmitter emitter) {
        synchronized (emitters) {
            emitters.remove(emitter);
        }
    }
}
