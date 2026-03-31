package file_processor.file_processor.service;

import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.usermodel.*;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;

@Slf4j
@Service
public class FileValidatorImpl implements FileValidator{


    @SneakyThrows
    @Override
    public boolean validateFirstRows(byte[] file){
        ByteArrayInputStream bis = new ByteArrayInputStream(file);
        Workbook workbook = WorkbookFactory.create(bis);
        Sheet sheet = workbook.getSheetAt(0);
        if (sheet == null) {
            log.info("Файл не содержит листов");
            return false;
        }

        for (int rowIndex = 0; rowIndex < 2; rowIndex++) {
            Row row = sheet.getRow(rowIndex);
            if (row == null) {
                log.info("Строка {}, полностью пуста", (rowIndex + 1));
                return false;
            }
            for (int colIndex = 0; colIndex < 3; colIndex++) {
                Cell cell = row.getCell(colIndex);
                if (isCellEmpty(cell)) {
                    log.info("Ячейка в строке {}, колонке {} не заполнена", rowIndex + 1, colIndex + 1);
                    return false;
                }
            }
        }
        return true;
    }

    private boolean isCellEmpty(Cell cell) {
        if (cell == null) return true;
        return switch (cell.getCellType()) {
            case STRING -> cell.getStringCellValue().trim().isEmpty();
            case BLANK -> true;
            case NUMERIC, BOOLEAN, FORMULA -> false;
            default -> true;
        };
    }
}
