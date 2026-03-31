package file_processor.file_processor.kafka;


import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@AllArgsConstructor
public class KafkaProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;


    public void send(String topic, String key, String message) {
        log.info("Topic = {}, key = {}, message = {}", topic, key, message);
        kafkaTemplate.send(topic, key, message);
    }

}
