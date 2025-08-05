package com.example.excelimporter;

import com.example.excelimporter.service.ExcelToJpaImporter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.io.InputStream;

@SpringBootApplication
public class ExcelImporterApplication implements CommandLineRunner {

	private static final Logger log = LoggerFactory.getLogger(ExcelImporterApplication.class);

	private final ExcelToJpaImporter importer;

	public ExcelImporterApplication(ExcelToJpaImporter importer) {
		this.importer = importer;
	}

	public static void main(String[] args) {
		SpringApplication.run(ExcelImporterApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		log.info("Starting Excel import…");
		try (InputStream is = getClass().getResourceAsStream("/api/fruits.xlsx")) {
			if (is == null) {
				log.error("fruits.xlsx not found on classpath");
				throw new IllegalStateException("fruits.xlsx not found on classpath");
			}
			importer.importFromExcel(is);
			log.info("Excel import completed successfully.");
		} catch (Exception e) {
			log.error("Excel import failed", e);
			throw e;
		}
	}
}
