package file_processor.file_processor.kafka;

import file_processor.file_processor.dto.ExcelFile;
import file_processor.file_processor.service.FileValidator;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@AllArgsConstructor
@Service
public class KafkaConsumerService {

    private final FileValidator fileValidator;

    private final KafkaProducerService kafkaProducerService;

    @KafkaListener(topics = "file", groupId = "file")
    public void listen(ExcelFile message) {
        log.info("message = {}", message);
        fileValidator.validateFirstRows(message.getFileByte());
    }
}
