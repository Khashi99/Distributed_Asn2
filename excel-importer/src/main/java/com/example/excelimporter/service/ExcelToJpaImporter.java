package com.example.excelimporter.service;

import com.example.excelimporter.model.MonthAbbrevConverter;
import com.example.excelimporter.model.FruitPrice;
import com.example.excelimporter.repository.FruitPriceRepository;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.math.BigDecimal;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;

@Component
public class ExcelToJpaImporter {

    private final FruitPriceRepository repo;
    private final MonthAbbrevConverter monthConverter = new MonthAbbrevConverter();

    public ExcelToJpaImporter(FruitPriceRepository repo) {
        this.repo = repo;
    }

    /**
     * Reads the first sheet of the given .xlsx stream, expecting:
     *   • row 0: header cells [“Fruit”, “Jan”, “Feb”, …]
     *   • rows 1.N: [fruitName, priceInJan, priceInFeb, …]
     */
    public void importFromExcel(InputStream excelStream) throws Exception {
        Workbook wb = new XSSFWorkbook(excelStream);
        Sheet sheet = wb.getSheetAt(0);

        // 1) Read header row → build List<Month>
        Row header = sheet.getRow(0);
        List<Month> months = new ArrayList<>();
        for (int c = 1; c < header.getLastCellNum(); c++) {
            Cell cell = header.getCell(c);
            if (cell == null || cell.getCellType() != CellType.STRING) {
                throw new IllegalStateException("Expected month name at header column " + c);
            }
            String abbrev = cell.getStringCellValue().trim();
            months.add(monthConverter.convertToEntityAttribute(abbrev));
        }

        // 2) Read data rows: fruit + one price per month
        for (int r = 1; r <= sheet.getLastRowNum(); r++) {
            Row row = sheet.getRow(r);
            if (row == null) continue;

            Cell fruitCell = row.getCell(0);
            if (fruitCell == null || fruitCell.getCellType() != CellType.STRING) {
                continue;
            }
            String fruitName = fruitCell.getStringCellValue().trim();

            for (int c = 1; c < row.getLastCellNum(); c++) {
                Cell priceCell = row.getCell(c);
                if (priceCell == null || priceCell.getCellType() != CellType.NUMERIC) {
                    continue;
                }
                BigDecimal price = BigDecimal.valueOf(priceCell.getNumericCellValue());
                Month month = months.get(c - 1);
                FruitPrice entity = new FruitPrice(fruitName, month, price);
                repo.save(entity);
            }
        }

        wb.close();
    }
}
