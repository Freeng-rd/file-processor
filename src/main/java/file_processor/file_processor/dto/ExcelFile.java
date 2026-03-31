package file_processor.file_processor.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ExcelFile {

    private String hash;

    private String name;

    private String originalName;

    private long size;

    private byte[] fileByte;

}
